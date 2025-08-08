import org.edids.klotski.Board;
import org.edids.klotski.Piece;
import org.edids.klotski.ui.GameUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

public class TestGameUI
{
	GameUI ui;
	Piece piece;
	Board.Coord north, west, east, south;
	String initialConfig = null; // "|0 #1 |3 |8 -9 |11 .13 .14 .16 .19";
	@BeforeEach
	void prepareTest(){
		ui = new GameUI();
		initialConfig = ui.getBoard().getConfiguration();
		piece = ui.getBoard().getPieceAt(19);
		north = Board.Coord.directions.get('N');
		west = Board.Coord.directions.get('W');

	}
	@Test
	void testReset()
	{
		ui.getBoard().movePiece(piece,west);
		ui.getBoard().movePiece(piece,west);
		ui.reset();
		assertEquals(ui.getBoard().getConfiguration(), initialConfig);
	}
	@Test
	void testSaveLoad()
	{
		ui.getBoard().movePiece(piece,west);
		ui.save();
		GameUI uiLoaded = new GameUI();
		uiLoaded.load();
		assertEquals(ui.getBoard().getConfiguration(),uiLoaded.getBoard().getConfiguration());
	}


	@Test
	public void testGetBoard() {
		// Test that board exists
		assertNotNull(ui.getBoard());

		//test the board loaded has the standard configuration
		assertEquals(ui.getBoard().getConfiguration(), initialConfig);
	}


}