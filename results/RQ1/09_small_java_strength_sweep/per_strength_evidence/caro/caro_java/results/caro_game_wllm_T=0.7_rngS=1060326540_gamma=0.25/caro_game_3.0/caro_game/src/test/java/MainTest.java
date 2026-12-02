
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Call the main method without any arguments
        Main.main(new String[0]);
        // No assertions needed as the main method is expected to return normally without side effects
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: Create a 10x10 game board
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls: Play nine interleaved legal moves to create a horizontal win for 'X'
        assertTrue(game.play(0, 0));  // X
        assertTrue(game.play(1, 0));  // O
        assertTrue(game.play(0, 1));  // X
        assertTrue(game.play(1, 1));  // O
        assertTrue(game.play(0, 2));  // X
        assertTrue(game.play(1, 2));  // O
        assertTrue(game.play(0, 3));  // X
        assertTrue(game.play(1, 3));  // O
        assertTrue(game.play(0, 4));  // X

        // Expected: 'X' wins, isDraw is false, history size is 9, and specific cells are 'X'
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
        // Fixture: Create a 3x3 game board
        Main.CaroGame game = new Main.CaroGame(3);

        // Calls: Play two moves, first on an empty cell, second on an already occupied cell
        assertTrue(game.play(0, 0));  // X
        assertFalse(game.play(0, 0)); // O (Invalid move)

        // Expected: Current player remains 'O', history size remains 1, first played cell is 'X', no winner
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }
}