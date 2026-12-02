import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None
        // Calls: Main.main(new String[0])
        // Expected: Main.main returns normally without exception
        // Derivation: Main.main is specified to perform no I/O, exit, or persistent mutations
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: new Main.CaroGame(10)
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Calls: 
        assertTrue(caroGame.play(0, 0)); // X
        assertTrue(caroGame.play(1, 0)); // O
        assertTrue(caroGame.play(0, 1)); // X
        assertTrue(caroGame.play(1, 1)); // O
        assertTrue(caroGame.play(0, 2)); // X
        assertTrue(caroGame.play(1, 2)); // O
        assertTrue(caroGame.play(0, 3)); // X
        assertTrue(caroGame.play(1, 3)); // O
        assertTrue(caroGame.play(0, 4)); // X

        // Expected:
        assertEquals(Character.valueOf('X'), caroGame.getWinner()); // Winner should be X
        assertFalse(caroGame.isDraw()); // It is not a draw
        assertEquals(9, caroGame.getHistorySize()); // History should be 9
        assertEquals('X', caroGame.getCell(0, 0)); // Cell (0, 0) should be X
        assertEquals('X', caroGame.getCell(0, 1)); // Cell (0, 1) should be X
        assertEquals('X', caroGame.getCell(0, 2)); // Cell (0, 2) should be X
        assertEquals('X', caroGame.getCell(0, 3)); // Cell (0, 3) should be X
        assertEquals('X', caroGame.getCell(0, 4)); // Cell (0, 4) should be X

        // Derivation:
        // Sequence of legal moves with X forming a horizontal line in the 5 first cells of the row 0
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: new Main.CaroGame(3)
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Calls: 
        assertTrue(caroGame.play(0, 0)); // X
        assertFalse(caroGame.play(0, 0)); // O attempts to play on the same spot

        // Expected:
        assertEquals('O', caroGame.getCurrentPlayer()); // Current player should still be O
        assertEquals(1, caroGame.getHistorySize()); // History should be 1
        assertEquals('X', caroGame.getCell(0, 0)); // Cell (0, 0) should be X
        assertNull(caroGame.getWinner()); // No winner yet

        // Derivation:
        // First move is valid, so X places stone on (0, 0). Second move is on the same spot, thus it's an invalid move, leaving the state unchanged
    }
}