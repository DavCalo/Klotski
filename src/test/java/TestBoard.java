import org.edids.klotski.Board;
import org.edids.klotski.Piece;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestBoard
{
	Board board;
	Piece piece;
	Board.Coord north,west;
	String initialConfig = "|0 #1 |3 |8 -9 |11 .13 .14 .16 .19";
	@BeforeEach
	void prepareTest(){
		board = new Board(initialConfig);
		piece = board.getPieceAt(19);
		north = Board.Coord.directions.get('N');
		west = Board.Coord.directions.get('W');

	}

	@Test
	void testMove()
	{
		board.movePiece(piece,north);
		assertEquals(board.getConfiguration(), "|0 #1 |3 |8 -9 |11 .13 .14 .16 .19"); //test NO movement done
		board.movePiece(piece,west);
		assertEquals(board.getConfiguration(), "|0 #1 |3 |8 -9 |11 .13 .14 .16 .18"); //test for movement DONE
	}

	@Test
	void testUndo()
	{
		board.movePiece(piece,west);
		assertTrue(board.undo());
		assertEquals(board.getConfiguration(), initialConfig);
		assertEquals(0, board.getNumberOfMoves());

		// Annulla quando non ci sono mosse da annullare
		assertFalse(board.undo());
	}
	@Test
	void testUndoWhenNoMoves()
	{
		board.undo();
		board.undo();
		assertEquals(board.getConfiguration(), initialConfig);
	}

	@Test
	void testNumberOfMoves()
	{
		board.movePiece(piece,north);   //NO movements
		board.movePiece(piece,west);    //movement
		board.movePiece(piece,west);    //movement
		assertEquals(board.getNumberOfMoves(), 2);
	}

	@Test
	void testWinCondition()
	{
		// |##|
		// |##|
		// |--|
		// |..|
		// .  .
		assertFalse(new Board("|0 #1 |3 |8 -9 |11 .13 .14 .16 .19").winCondition());
		//|--|
		//|..|
		//|..|
		//|##|
		// ##
		assertTrue(new Board("|0 |3 |8 |11 -1 .5 .6 .9 .10 #13").winCondition());
	}

	@Test
	void testIsEmpty()
	{
		// |##|
		// |##|
		// |--|
		// |..|
		// .  .
		for (int x=0;x<4;x++){
			for (int y=0;y<5;y++){
				assertEquals(board.isEmpty(x,y), (y==4 && (x==1 || x==2)));
			}
		}
	}
	@Test
	public void testGetPieceAt() {
		// Test con una posizione valida
		piece = board.getPieceAt(0);
		assertNotNull(piece);
		assertEquals("|0", piece.toString());

		// Test con una posizione inesistente
		Piece nullPiece = board.getPieceAt(20);
		assertNull(nullPiece);
	}

	@Test
	public void testGetConfiguration() {
		assertEquals(initialConfig, board.getConfiguration());
	}

}
