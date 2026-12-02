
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
        assertTrue(game.play(0, 0));  // 'X' plays at (0,0)
        assertTrue(game.play(1, 0));  // 'O' plays at (1,0)
        assertTrue(game.play(0, 1));  // 'X' plays at (0,1)
        assertTrue(game.play(1, 1));  // 'O' plays at (1,1)
        assertTrue(game.play(0, 2));  // 'X' plays at (0,2)
        assertTrue(game.play(1, 2));  // 'O' plays at (1,2)
        assertTrue(game.play(0, 3));  // 'X' plays at (0,3)
        assertTrue(game.play(1, 3));  // 'O' plays at (1,3)
        assertTrue(game.play(0, 4));  // 'X' plays at (0,4)

        // Expected: Winner should be 'X', no draw, history size should be 9, and specific cells should be 'X'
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

        // Calls: Play twice at the same position (0,0)
        assertTrue(game.play(0, 0));  // 'X' plays at (0,0)
        assertFalse(game.play(0, 0)); // 'O' tries to play at the same position

        // Expected: Current player should remain 'O', history size should remain 1, (0,0) should be 'X', and no winner
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }
}