import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None
        // Calls: Main.main(new String[0])
        // Expected: Main.main returns normally without exception
        // Derivation: Main.main is specified to perform no I/O, no exit, and no persistent mutations.
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: new Main.CaroGame(10)
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Calls: 
        boolean result1 = caroGame.play(0, 0);
        boolean result2 = caroGame.play(1, 0);
        boolean result3 = caroGame.play(0, 1);
        boolean result4 = caroGame.play(1, 1);
        boolean result5 = caroGame.play(0, 2);
        boolean result6 = caroGame.play(1, 2);
        boolean result7 = caroGame.play(0, 3);
        boolean result8 = caroGame.play(1, 3);
        boolean result9 = caroGame.play(0, 4);

        // Expected: 
        assertEquals(true, result1);
        assertEquals(true, result2);
        assertEquals(true, result3);
        assertEquals(true, result4);
        assertEquals(true, result5);
        assertEquals(true, result6);
        assertEquals(true, result7);
        assertEquals(true, result8);
        assertEquals(true, result9);
        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertEquals(false, caroGame.isDraw());
        assertEquals(9, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals('X', caroGame.getCell(0, 1));
        assertEquals('X', caroGame.getCell(0, 2));
        assertEquals('X', caroGame.getCell(0, 3));
        assertEquals('X', caroGame.getCell(0, 4));

        // Derivation: 
        // X makes 5 successful moves at (0, 0-4) alternating with O's moves, triggering a horizontal win for X on the final move.
        // History should be 9, not a draw, currentPlayer should be X as the mover after the terminal move.
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: new Main.CaroGame(3)
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Calls:
        boolean result1 = caroGame.play(0, 0);
        boolean result2 = caroGame.play(0, 0);

        // Expected:
        assertEquals(true, result1);
        assertEquals(false, result2);
        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertNull(caroGame.getWinner());

        // Derivation:
        // First move is legal for X, then second attempt to play in the same spot by O is invalid, leaving board unchanged.
        // Current player should toggle to 'O' after first legal X move, remain unchanged with second illegal move.
        // History should be 1, winner should be null as the game isn't terminal.
    }
}