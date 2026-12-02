import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that the main method runs without throwing any exceptions.
        Main.main(new String[0]);
        // No assertions needed as main should return normally without side effects.
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: Create a new CaroGame instance with a 10x10 board.
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls: Perform a series of valid moves to create a horizontal line of 5 'X's.
        assertTrue(game.play(0, 0));
        game.play(1, 0);
        assertTrue(game.play(0, 1));
        game.play(1, 1);
        assertTrue(game.play(0, 2));
        game.play(1, 2);
        assertTrue(game.play(0, 3));
        game.play(1, 3);
        assertTrue(game.play(0, 4));

        // Expected: Verify the winner is 'X', game is not a draw, history is 9, and the correct cells are 'X'.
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
        // Fixture: Create a new CaroGame instance with a 3x3 board.
        Main.CaroGame game = new Main.CaroGame(3);

        // Calls: Perform two moves, the second being invalid.
        assertTrue(game.play(0, 0));
        assertFalse(game.play(0, 0));

        // Expected: Verify the current player is 'O', history is 1, the cell (0,0) is 'X', and there is no winner.
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }
}