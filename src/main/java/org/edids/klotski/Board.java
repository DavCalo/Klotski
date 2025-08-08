package org.edids.klotski;

import java.io.Serializable;
import java.util.*;

public class Board implements Comparable<Board>, MovedPieceListener, Serializable
{
    protected Vector<Piece> pieces = new Vector<>(10);
    protected Piece[][] griglia = new Piece[4][5];
    protected Coord[] emptyCells = new Coord[2] ;
    private String status;
    private Stack<Move> moves= new Stack<>();

    /**
     * Costruttore della classe Board.
     *
     * @param config una stringa che rappresenta la configurazione iniziale del
     *               gioco.
     */
    public Board(String config)
    {
        updateFromString(config);
        updateStatus();

    }

    /**
     * Costruttore protetto vuoto utilizzato internamente.
     */
    protected Board(){}

    /**
     * Restituisce il pezzo situato nella posizione specificata.
     *
     * @param pos la posizione del pezzo da cercare.
     * @return il pezzo corrispondente alla posizione specificata, o null se non è
     *         presente alcun pezzo in quella posizione.
     */
    public Piece getPieceAt(int pos)
    {
        for (Piece p: pieces) if (p.getPosition() == pos) return p;
        return null;
    }

    /**
     * Aggiorna la configurazione del gioco a partire da una stringa.
     *
     * @param config una stringa che rappresenta la nuova configurazione del gioco.
     */
    private void updateFromString(String config)
    {
        Scanner read = new Scanner(config);
        for(int i = 0; i < 10; i++)
        {
            if (pieces.size() == i)
            {
                Piece toAdd =new Piece(read.next());
                toAdd.addMovedPieceListener(this);
                pieces.add(toAdd);
            }
            else
                pieces.get(i).updateFromString(read.next());
        }
        read.close();
        updateGriglia();
        updateStatus();
    }

    /**
     * Aggiunge un listener per la notifica di spostamento dei pezzi.
     *
     * @param mpl il listener da aggiungere.
     */
    public void addMovedPieceListener(MovedPieceListener mpl){
        for (Piece p: pieces) p.addMovedPieceListener(mpl);
    }

    /**
     * Restituisce il numero di mosse effettuate.
     *
     * @return il numero di mosse effettuate.
     */
    public int getNumberOfMoves(){
        return moves.size();
    }

    /**
     * Restituisce i pezzi presenti sulla griglia.
     *
     * @return un vettore contenente i pezzi presenti sulla griglia.
     */
    public Vector<Piece> getPieces() {
        return pieces;
    }

    /**
     * Sposta un pezzo nella direzione specificata.
     *
     * @param pieceToMove il pezzo da spostare.
     * @param dir         la direzione in cui spostare il pezzo.
     */
    public void movePiece(Piece pieceToMove, Coord dir)
    {
        if(dir.getX() == 0 && dir.getY() == 0) return;
        if (!pieceToMove.canMove(dir.x,dir.y, this)) return;
        moves.add(new Move(pieceToMove,dir));
        pieceToMove.move(dir.x, dir.y);
        updateGriglia();
        updateStatus();
    }

    /**
     * Annulla l'ultima mossa effettuata.
     *
     * @return true se l'annullamento della mossa è avvenuto con successo, false se
     *         non ci sono mosse da annullare.
     */
    public boolean undo()
    {
        if (moves.empty())
            return false;
        Move lastMove = moves.pop();
        lastMove.getPiece().move(lastMove.getDirection().opposite());
        return true;
    }

    /**
     * Aggiorna la griglia del gioco a partire dalla posizione dei pezzi.
     */
    protected void updateGriglia()
    {
        griglia = new Piece[4][5];
        for (Piece p : pieces)
            for (int x=p.x; x<p.x+p.width;x++)
                for (int y=p.y; y<p.y+p.height;y++)
                    griglia[x][y]=p;
    }

    /**
     * Verifica se è stata soddisfatta la condizione di vittoria.
     *
     * @return true se la condizione di vittoria è stata soddisfatta, false
     *         altrimenti.
     */
    public boolean winCondition() {
        return getConfiguration().contains("#13");
    }

    /**
     * Verifica se le coordinate specificate sono valide all'interno della griglia
     * del gioco.
     *
     * @param x la coordinata x.
     * @param y la coordinata y.
     * @return true se le coordinate sono valide, false altrimenti.
     */
    protected static boolean isValid( int x, int y)
    {
        return (y >= 0 && y < 5 && x >= 0 && x < 4);
    }

    /**
     * Verifica se la cella specificata è vuota.
     *
     * @param x la coordinata x della cella.
     * @param y la coordinata y della cella.
     * @return true se la cella è vuota, false altrimenti.
     */
    public boolean isEmpty( int x, int y)
    {
        if (!isValid(x,y)) return false;
        return  griglia[x][y]== null;
    }

    /**
     * Aggiorna lo stato del gioco a partire dalla disposizione dei pezzi sulla
     * griglia.
     */
    protected void updateStatus()
    {
        status = "";
        int empty=0;
        for(int y=0; y<5; y++)
        {
            for(int x=0; x<4; x++)
            {
                if (griglia[x][y] == null)
                {
                    emptyCells[empty++] = new Coord(x, y);
                    status += " ";
                }
                else
                {
                    status += griglia[x][y].type;
                }
            }
            status += "\n";
        }
    }

    /**
     * Restituisce una rappresentazione testuale dello stato del gioco.
     *
     * @return una stringa che rappresenta lo stato del gioco.
     */
    public String toString(){
        return status;
    }

    /**
     * Restituisce la configurazione corrente del gioco.
     *
     * @return una stringa che rappresenta la configurazione corrente del gioco.
     */
    public String getConfiguration()
    {
        Collections.sort(pieces);
        StringBuilder confBuilder = new StringBuilder();
        for (Piece piece : pieces)
            confBuilder.append(piece).append(" ");
        String configuration = confBuilder.toString().trim();
        return configuration;
    }

    @Override
    public int hashCode(){
        return status.hashCode();
    }

    @Override
    public int compareTo(Board o) {
        return status.compareTo(o.status);
    }

    @Override
    public boolean equals(Object o)
    {
        if (! (o instanceof Board)) return false;
        return status.equals(((Board)o).status);
    }

    @Override
    public void pieceMoved()
    {
        updateGriglia();
        updateStatus();
    }


    /**
     * Rappresenta una mossa effettuata su un pezzo del gioco.
     */
    private static class Move implements Serializable
    {
        private Piece piece;
        private Coord direction;

        /**
         * Crea una nuova istanza della classe Move.
         *
         * @param piece     il pezzo coinvolto nella mossa.
         * @param direction la direzione della mossa.
         */
        public Move(Piece piece, Coord direction)
        {
            this.piece = piece;
            this.direction = direction;
        }

        /**
         * Restituisce il pezzo coinvolto nella mossa.
         *
         * @return il pezzo coinvolto nella mossa.
         */
        public Piece getPiece()
        {
            return piece;
        }

        /**
         * Restituisce la direzione della mossa.
         *
         * @return la direzione della mossa.
         */
        public Coord getDirection()
        {
            return direction;
        }
    }

    /**
     * Rappresenta una coppia di coordinate (x, y).
     */
    public static class Coord implements Serializable
    {
        public static final HashMap<Character, Coord> directions = new HashMap<>();
        static
        {
            directions.put('N',new Coord(0,-1));
            directions.put('S',new Coord(0,1));
            directions.put('W',new Coord(-1,0));
            directions.put('E',new Coord(1,0));
        }

        public int x,y;

        /**
         * Crea una nuova istanza della classe Coord.
         *
         * @param x la coordinata x.
         * @param y la coordinata y.
         */
        public Coord(int x, int y)
        {
            this.x = x;
            this.y = y;
        }

        /**
         * Aggiunge le coordinate specificate a quelle correnti.
         *
         * @param c le coordinate da aggiungere.
         * @return una nuova istanza della classe Coord che rappresenta la somma delle
         *         coordinate.
         */
        public Coord add(Coord c){
            return new Coord(x+c.x,y+c.y);
        }

        /**
         * Restituisce le coordinate opposte a quelle correnti.
         *
         * @return una nuova istanza della classe Coord che rappresenta le coordinate
         *         opposte a quelle correnti.
         */
        protected Coord opposite(){
            return new Coord(-x,-y);
        }

        /**
         *
         * @return la coordinata x
         */
        public int getX() {
            return x;
        }

        /**
         *
         * @return la coordinata y
         */
        public int getY() {
            return y;
        }

        @Override
        public String toString()
        {
            if ((x==-1) && (y==0)) return "W";
            if ((x==1) && (y==0)) return "E";
            if ((x==0) && (y==-1)) return "N";
            if ((x==0) && (y==1)) return "S";
            return "["+x+";"+y+"]";
        }
    }
    protected static final Coord[] directions={new Coord(-1,0), new Coord(1,0),new Coord(0,-1),new Coord(0,1)};
}
