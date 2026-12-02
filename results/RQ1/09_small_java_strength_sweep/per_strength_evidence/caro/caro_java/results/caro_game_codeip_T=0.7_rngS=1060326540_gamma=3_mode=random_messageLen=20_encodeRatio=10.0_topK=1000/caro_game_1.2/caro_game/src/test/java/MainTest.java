
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test case for checking a horizontal win with player 'X'
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaved legal moves leading to a horizontal win for 'X'
        assertTrue(game.play(0, 0)); // X
        assertTrue(game.play(1, 0)); // O
        assertTrue(game.play(0, 1)); // X
        assertTrue(game.play(1, 1)); // O
        assertTrue(game.play(0, 2)); // X
        assertTrue(game.play(1, 2)); // O
        assertTrue(game.play(0, 3)); // X
        assertTrue(game.play(1, 3)); // O
        assertTrue(game.play(0, 4)); // X

        // Assertions for the game state after winning move
        assertEquals(Character.valueOf('X'), game.getWinner());
        assertFalse(game.isDraw());
        assertEquals(9, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertEquals('X', game.getCell(0, 1));
        assertEquals('X', game.getCell(0, 2));
        assertEquals('X', game.getCell(0, 3));
        assertEquals('X', game.getCell(0, 4));
    }

    // Test case for checking invalid move invariance
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // First legal move
        assertTrue(game.play(0, 0)); // X
        // Second invalid move to the same cell
        assertFalse(game.play(0, 0)); // O

        // Assertions for the game state after the invalid move
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }

    // Test case for checking the entrypoint stability
    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]); // Should return normally without any side effects
        // No assertions needed as main is expected to perform no IO or side effects
    }
}