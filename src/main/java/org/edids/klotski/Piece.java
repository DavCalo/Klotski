package org.edids.klotski;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Vector;

public class Piece implements Comparable<Piece>, Serializable
{
    public int x, y, width, height;
    public char type;
    private transient Vector<MovedPieceListener> listeners;

    /**
     * Costruttore privato per creare un oggetto Piece.
     *
     * @param x     la coordinata x del pezzo
     * @param y     la coordinata y del pezzo
     * @param w     la larghezza del pezzo
     * @param h     l'altezza del pezzo
     * @param t     il tipo di pezzo
     */
    private Piece(int x, int y, int w, int h, char t)
    {
        this.x=x; this.y=y; this.width=w;this.height=h; this.type=t;
    }

    /**
     * Crea un nuovo oggetto Piece a partire dalla stringa di configurazione.
     *
     * @param conf la stringa di configurazione del pezzo
     */
    public Piece(String conf)
    {
        updateFromString(conf);
    }

    /**
     * Aggiorna le informazioni del pezzo a partire dalla stringa di configurazione.
     *
     * @param conf la stringa di configurazione del pezzo
     */
    public void updateFromString(String conf)
    {
        type = conf.charAt(0);
        Board.Coord dimensions = types.get(type);
        if (dimensions == null) throw new IllegalArgumentException();
        width = dimensions.getX();
        height = dimensions.getY();
        setCoordinates(Integer.parseInt(conf.substring(1)));
        fireMovedPieceEvent();
    }

    /**
     * Aggiunge un listener per l'evento di movimento del pezzo.
     *
     * @param listener il listener da aggiungere
     */
    public void addMovedPieceListener(MovedPieceListener listener)
    {
        if (listeners==null) listeners = new Vector<>();
        listeners.add(listener);
    }

    /**
     * Notifica tutti i listener registrati dell'evento di movimento del pezzo.
     */
    private void fireMovedPieceEvent()
    {
        if (listeners!=null)
            for (MovedPieceListener mpl:listeners) mpl.pieceMoved();
    }

    /**
     * Restituisce il tipo di pezzo.
     *
     * @return il tipo di pezzo
     */
    public char getType() {
        return type;
    }

    /**
     * Restituisce la coordinata x del pezzo.
     *
     * @return la coordinata x del pezzo
     */
    public int getX() {
        return x;
    }

    /**
     * Restituisce la coordinata y del pezzo.
     *
     * @return la coordinata y del pezzo
     */
    public int getY() {
        return y;
    }

    /**
     * Restituisce la larghezza del pezzo.
     *
     * @return la larghezza del pezzo
     */
    public int getWidth() {
        return width;
    }

    /**
     * Restituisce l'altezza del pezzo.
     *
     * @return l'altezza del pezzo
     */
    public int getHeight() {
        return height;
    }

    /**
     * Restituisce la posizione del pezzo.
     *
     * @return la posizione del pezzo
     */
    public int getPosition()
    {
        return x + y * 4;
    }

    /**
     * Verifica se il pezzo può essere spostato nella direzione specificata sulla board specificata.
     *
     * @param deltaX lo spostamento orizzontale
     * @param deltaY lo spostamento verticale
     * @param mappa  la board su cui verificare lo spostamento
     * @return true se il pezzo può essere spostato, altrimenti false
     */
    public boolean canMove(int deltaX, int deltaY, Board mappa)
    {
        if (deltaX == -1)
        {        //horiz movement
            if ((deltaY != 0)) return false;
            for (int j=y; j<y+height; j++)
                if (!mappa.isEmpty(x-1,j))
                    return false;
        }

        if (deltaX == 1)
        {        //horiz movement
            if ((deltaY != 0)) return false;
            for (int j=y; j<y+height; j++)
                if (!mappa.isEmpty(x+width,j))
                    return false;
        }

        if (deltaY == -1)
        {        //horiz movement
            if ((deltaX != 0)) return false;
            for (int i=x+deltaX; i<x+width+deltaX; i++)
                if (!mappa.isEmpty(i,y-1))
                    return false;
        }

        if (deltaY == 1)
        {        //horiz movement
            if ((deltaX != 0)) return false;
            for (int i=x+deltaX; i<x+width+deltaX; i++)
                if (!mappa.isEmpty(i,y+height))
                    return false;
        }
        return true;
    }

    /**
     * Restituisce un nuovo oggetto Piece con le coordinate del pezzo spostate nella direzione specificata.
     *
     * @param deltaX lo spostamento orizzontale
     * @param deltaY lo spostamento verticale
     * @return il nuovo oggetto Piece con le coordinate spostate
     */
    public Piece pieceMoved(int deltaX, int deltaY)
    {
        return new Piece(x+deltaX, y +deltaY,width,height,type);
    }

    /**
     * Sposta il pezzo nelle coordinate specificate.
     *
     * @param deltaX lo spostamento orizzontale
     * @param deltaY lo spostamento verticale
     */
    public void move(int deltaX, int deltaY)
    {
        x+=deltaX;
        y+=deltaY;
        fireMovedPieceEvent();
    }

    /**
     * Imposta le coordinate del pezzo a partire dalla posizione specificata.
     *
     * @param pos la posizione del pezzo
     */
    private void setCoordinates(int pos)
    {
        x = (pos & 0b11);               // keeps first 2 bits
        y = (pos & 0b11111100) >> 2;
    }

    @Override
    public String toString()
    {
        return "" + type + getPosition();
    }

    @Override
    public int compareTo(Piece o)
    {
        return Integer.compare(this.getPosition(), o.getPosition());
    }

    /**
     * Sposta il pezzo nelle coordinate specificate.
     *
     * @param coord le coordinate in cui spostare il pezzo
     */
    public void move(Board.Coord coord)
    {
        move(coord.x, coord.y);
    }

    // HashMap che mappa i tipi di pezzi alle loro dimensioni
    private static final HashMap<Character, Board.Coord> types = new HashMap<>();
    static
    {
        types.put('.',new Board.Coord(1,1));
        types.put('-',new Board.Coord(2,1));
        types.put('|',new Board.Coord(1,2));
        types.put('#',new Board.Coord(2,2));
    }
}
