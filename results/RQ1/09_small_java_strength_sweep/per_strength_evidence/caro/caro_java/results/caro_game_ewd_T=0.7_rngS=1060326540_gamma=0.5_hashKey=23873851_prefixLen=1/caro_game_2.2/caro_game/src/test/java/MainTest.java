import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that the main method runs without throwing any exceptions
        Main.main(new String[0]);
        // No persistent state is checked here as main is supposed to leave no state
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: Create a new game instance with a 10x10 board
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls: Play nine interleaved legal moves to form a horizontal line for player 'X'
        assertTrue(game.play(0, 0)); // X
        assertTrue(game.play(1, 0)); // O
        assertTrue(game.play(0, 1)); // X
        assertTrue(game.play(1, 1)); // O
        assertTrue(game.play(0, 2)); // X
        assertTrue(game.play(1, 2)); // O
        assertTrue(game.play(0, 3)); // X
        assertTrue(game.play(1, 3)); // O
        assertTrue(game.play(0, 4)); // X

        // Expected: Player 'X' wins, it's not a draw, history size is 9, and the correct cells are marked
        assertEquals(Character.valueOf('X'), game.getWinner());
        assertFalse(game.isDraw());
        assertEquals(9, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertEquals('X', game.getCell(0, 1));
        assertEquals('X', game.getCell(0, 2));
        assertEquals('X', game.getCell(0, 3));
        assertEquals('X', game.getCell(0, 4));
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: Create a new game instance with a 3x3 board
        Main.CaroGame game = new Main.CaroGame(3);

        // Calls: Try to play in the same cell twice
        assertTrue(game.play(0, 0)); // First move for player 'X' is valid
        assertFalse(game.play(0, 0)); // Second move for player 'X' is invalid (cell already occupied)

        // Expected: Current player remains 'O', history remains 1, cell (0,0) is 'X', and there is no winner
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }
}