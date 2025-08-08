import org.edids.klotski.Board;
import org.edids.klotski.Piece;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

public class TestPiece
{
	@Test
	void testCanMove()
	{
		Board board = new Board("|0 #1 |3 |8 -9 |11 .13 .14 .16 .19");
		assertEquals(board.getPieceAt(0).canMove(-1,0, board), false);
		assertEquals(board.getPieceAt(0).canMove(-1,0, board), false);
		assertEquals(board.getPieceAt(0).canMove(-1,0, board), false);
		assertEquals(board.getPieceAt(19).canMove(-1,0, board), true);
	}
	@Test
	void testMove()
	{
		Board board = new Board("|0 #1 |3 |8 -9 |11 .13 .14 .16 .19");
		Piece piece1 = board.getPieceAt(16);
		Piece piece2 = board.getPieceAt(14);
		piece1.move(+1,0);
		piece2.move(0,1);
		assertEquals(piece1.getPosition(), 17);
		assertEquals(piece2.getPosition(), 18);

	}
}
