package org.edids.klotski.ui;

import org.edids.klotski.Board;
import org.edids.klotski.Piece;
import org.edids.klotski.Solver;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.*;
import java.awt.Color;


public class BoardUI extends JPanel
{
    public Board board;
    private Vector<PieceUI> pieces;

    /**
     * Crea una nuova istanza di BoardUI utilizzando una configurazione specificata.
     *
     * @param conf la configurazione del board
     */
    public BoardUI(String conf)
    {
        this(new Board(conf));
    }

    /**
     * Crea una nuova istanza di BoardUI utilizzando un oggetto Board specificato.
     *
     * @param board il board da utilizzare
     */
    public BoardUI(Board board)
    {
        super();
        this.board = board;
        reloadConfiguration();
        setLayout(null);
        setMaximumSize(new Dimension(4*PieceUI.cellSize,5*PieceUI.cellSize));
        setPreferredSize(getMaximumSize());
        setMinimumSize(getMaximumSize());
        setBorder(new LineBorder(Color.LIGHT_GRAY, 10));
	    setOpaque(true);
    }

    /**
     * Ricarica la configurazione del board e aggiorna la visualizzazione dei pezzi.
     */
    private void reloadConfiguration()
    {
        pieces = new Vector<>();
        for (Piece p : board.getPieces())
        {
            PieceUI pui  =new PieceUI(p);
            add(pui);
            pieces.add(pui);
        }
    }

    /**
     * Restituisce l'oggetto PieceUI corrispondente alla rappresentazione testuale specificata.
     *
     * @param x la rappresentazione testuale del pezzo
     * @return l'oggetto PieceUI corrispondente, o null se non viene trovato
     */
    private PieceUI getPiece(String x)
    {
        for(PieceUI p:pieces)
        {
            if (p.piece.toString().equals(x))
            {
                return p;
            }
        }
        return null;
    }

    /**
     * Restituisce il board associato a BoardUI.
     *
     * @return il board associato
     */
    public Board getBoard(){
        return board;
    }

    /**
     * Verifica se un pezzo può essere spostato nella direzione specificata.
     *
     * @param p  il pezzo da spostare
     * @param dx lo spostamento orizzontale
     * @param dy lo spostamento verticale
     * @return true se il pezzo può essere spostato, altrimenti false
     */
    public boolean canMove(Piece p, int dx, int dy)
    {
        return p.canMove(dx,dy,board);
    }

    /**
     * Esegue la mossa migliore calcolata dall'algoritmo di risoluzione del puzzle.
     */
    public void bestMove()
    {
        String nextMove = Solver.bestMove(board.getConfiguration());
        if (nextMove == null) return;
        PieceUI toMove = getPiece(nextMove.substring(0,nextMove.length()-1));
        switch (nextMove.charAt(nextMove.length()-1))
        {
            case 'N': board.movePiece(toMove.piece,new Board.Coord(0,-1)); break;
            case 'S': board.movePiece(toMove.piece,new Board.Coord(0,1)); break;
            case 'W': board.movePiece(toMove.piece,new Board.Coord(-1,0)); break;
            case 'E': board.movePiece(toMove.piece,new Board.Coord(1,0)); break;
        }
    }



}