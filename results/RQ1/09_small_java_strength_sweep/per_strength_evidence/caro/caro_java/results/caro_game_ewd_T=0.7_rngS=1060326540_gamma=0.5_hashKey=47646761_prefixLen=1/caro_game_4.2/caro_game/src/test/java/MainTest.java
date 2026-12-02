
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None, Main.main does not interact with the state.
        // Calls: Main.main(String[] args)
        Main.main(new String[0]);
        // Expected: Main.main completes without exceptions or side effects.
        // Since Main does no I/O or other side effect, there is no state to check.
        // The absence of an exception is the expected outcome.
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: New game with board size 10.
        Main.CaroGame caroGame = new Main.CaroGame(10);
        // Calls: Play nine interleaved moves to form a horizontal win for player X.
        assertTrue(caroGame.play(0, 0)); // X
        assertTrue(caroGame.play(1, 0)); // O
        assertTrue(caroGame.play(0, 1)); // X
        assertTrue(caroGame.play(1, 1)); // O
        assertTrue(caroGame.play(0, 2)); // X
        assertTrue(caroGame.play(1, 2)); // O
        assertTrue(caroGame.play(0, 3)); // X
        assertTrue(caroGame.play(1, 3)); // O
        assertTrue(caroGame.play(0, 4)); // X (WIN)
        // Expected: Player X wins after nine plays, game is not a draw, nine plays made.
        assertEquals(Character.valueOf('X'), caroGame.getWinner()); // X wins
        assertFalse(caroGame.isDraw()); // It is not a draw
        assertEquals(9, caroGame.getHistorySize()); // History should have nine plays
        assertEquals('X', caroGame.getCell(0, 0)); // Cell (0, 0) should be X
        assertEquals('X', caroGame.getCell(0, 1)); // Cell (0, 1) should be X
        assertEquals('X', caroGame.getCell(0, 2)); // Cell (0, 2) should be X
        assertEquals('X', caroGame.getCell(0, 3)); // Cell (0, 3) should be X
        assertEquals('X', caroGame.getCell(0, 4)); // Cell (0, 4) should be X
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: New game with board size 3.
        Main.CaroGame caroGame = new Main.CaroGame(3);
        // Calls: Play the same move twice, once valid, once invalid.
        assertTrue(caroGame.play(0, 0)); // First move is valid, X places stone
        assertFalse(caroGame.play(0, 0)); // Second move is on the same spot, invalid
        // Expected: Current player is O (did not switch due to invalid move),
        // History should have one valid move only.
        assertEquals('O', caroGame.getCurrentPlayer()); // Current player is O
        assertEquals(1, caroGame.getHistorySize()); // History should have one valid move only
        assertEquals('X', caroGame.getCell(0, 0)); // Cell (0, 0) should be X
        assertNull(caroGame.getWinner()); // No winner yet
    }
}