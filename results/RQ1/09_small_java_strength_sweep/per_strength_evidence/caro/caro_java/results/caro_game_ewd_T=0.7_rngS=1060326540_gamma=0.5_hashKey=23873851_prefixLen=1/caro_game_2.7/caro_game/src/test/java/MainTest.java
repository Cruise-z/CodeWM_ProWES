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
        // Initialize a new game with a 10x10 board
        Main.CaroGame game = new Main.CaroGame(10);

        // Make nine interleaved legal moves to create a horizontal winning condition for 'X'
        assertTrue(game.play(0, 0));
        game.play(1, 0);
        assertTrue(game.play(0, 1));
        game.play(1, 1);
        assertTrue(game.play(0, 2));
        game.play(1, 2);
        assertTrue(game.play(0, 3));
        game.play(1, 3);
        assertTrue(game.play(0, 4));

        // Verify the game state after the winning move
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
        // Initialize a new game with a 3x3 board
        Main.CaroGame game = new Main.CaroGame(3);

        // Make the first legal move
        assertTrue(game.play(0, 0));
        assertEquals('X', game.getCell(0, 0));
        assertEquals(1, game.getHistorySize());
        assertEquals('O', game.getCurrentPlayer());

        // Attempt to make an illegal move to the same cell
        assertFalse(game.play(0, 0));
        assertEquals('X', game.getCell(0, 0));
        assertEquals(1, game.getHistorySize());
        assertEquals('O', game.getCurrentPlayer());
        assertNull(game.getWinner());
    }
}