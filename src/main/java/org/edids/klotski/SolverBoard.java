package org.edids.klotski;

import java.util.ArrayList;
import java.util.List;

public class SolverBoard extends Board
{
	private SolverBoard previous;
	private Piece movedPiece, undoPiece;
	private Coord undoDirection;

	/**
	 * Crea una nuova istanza della classe SolverBoard con la configurazione specificata.
	 *
	 * @param configurazione la stringa che rappresenta la configurazione del gioco.
	 */
	public SolverBoard(String configurazione)
	{
		super(configurazione);
	}

	/**
	 * Crea una nuova istanza della classe SolverBoard a partire da un'altra istanza.
	 *
	 * @param prev l'istanza precedente di SolverBoard.
	 */
	private SolverBoard(SolverBoard prev)
	{
		previous = prev;
	}

	/**
	 * Restituisce la stringa che rappresenta la mossa effettuata.
	 *
	 * @return la stringa che rappresenta la mossa effettuata.
	 */
	public String getMove()
	{
		return movedPiece.toString() + undoDirection.toString();
	}

	/**
	 * Restituisce l'istanza precedente di SolverBoard.
	 *
	 * @return l'istanza precedente di SolverBoard.
	 */
	public SolverBoard getPrevious()
	{
		return previous;
	}

	/**
	 * Restituisce una lista di tutte le possibili mosse dalla configurazione attuale.
	 *
	 * @return una lista di SolverBoard che rappresentano le possibili mosse.
	 */
	public List<SolverBoard> possibleMoves()
	{
		List<SolverBoard> ret = new ArrayList<>();
		for (Coord ec : emptyCells )
		{
			for (Coord dir:directions)
			{
				Coord next =  dir.add(ec);
				if (isValid(next.x, next.y))
				{
					if (griglia[next.x][next.y] != null && griglia[next.x][next.y].canMove(-dir.x,-dir.y, this))
					{
						ret.add(newMove(griglia[next.x][next.y],dir.opposite()));
					}
				}
			}
		}
		return ret;
	}

	/**
	 * Crea un nuovo SolverBoard che rappresenta una mossa effettuata.
	 *
	 * @param pieceToMove il pezzo da spostare.
	 * @param dir         la direzione dello spostamento.
	 * @return un nuovo SolverBoard con la mossa effettuata.
	 */
	private SolverBoard newMove(Piece pieceToMove, Coord dir)
	{
		SolverBoard ret = new SolverBoard(this);
		for (Piece p:pieces)
		{
			if (p == pieceToMove)
			{
				ret.undoPiece = pieceToMove.pieceMoved(dir.x, dir.y);
				ret.pieces.add(ret.undoPiece);
			}
			else
			{
				ret.pieces.add(p);
			}
		}
		ret.movedPiece=pieceToMove;
		ret.undoDirection = new Coord(dir.x, dir.y);
		ret.updateGriglia();
		ret.updateStatus();
		return ret;
	}
}
