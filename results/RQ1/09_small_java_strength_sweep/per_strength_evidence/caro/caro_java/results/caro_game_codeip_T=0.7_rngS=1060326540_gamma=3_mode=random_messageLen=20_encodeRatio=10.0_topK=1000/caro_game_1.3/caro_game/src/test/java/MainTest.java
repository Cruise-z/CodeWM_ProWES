
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test case for checking a horizontal win with player 'X'
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        // Interleaved legal moves leading to a horizontal win for 'X'
        assertTrue(game.play(0, 0));
        assertTrue(game.play(1, 0));
        assertTrue(game.play(0, 1));
        assertTrue(game.play(1, 1));
        assertTrue(game.play(0, 2));
        assertTrue(game.play(1, 2));
        assertTrue(game.play(0, 3));
        assertTrue(game.play(1, 3));
        assertTrue(game.play(0, 4));

        // Assertions to verify the game state after the winning move
        assertEquals(Character.valueOf('X'), game.getWinner());
        assertFalse(game.isDraw());
        assertEquals(9, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertEquals('X', game.getCell(0, 1));
        assertEquals('X', game.getCell(0, 2));
        assertEquals('X', game.getCell(0, 3));
        assertEquals('X', game.getCell(0, 4));
    }

    // Test case for checking invalid move invariance on a 3x3 board
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);

        // First legal move by 'X'
        assertTrue(game.play(0, 0));
        assertEquals('X', game.getCell(0, 0));
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());

        // Second invalid move to the same cell by 'O'
        assertFalse(game.play(0, 0));
        assertEquals('X', game.getCell(0, 0));
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());

        // Verify no winner yet
        assertNull(game.getWinner());
    }

    // Test case for ensuring the main entry point behaves correctly
    @Test
    public void testMainEntrypoint() {
        // Call the main method with no arguments
        Main.main(new String[0]);

        // Since the main method is specified to perform no IO, no exit, and no
        // persistent mutations, we just assert that it returns normally
        // without throwing any exceptions.
        // No specific assertions needed beyond the fact that no exception is thrown.
    }
}