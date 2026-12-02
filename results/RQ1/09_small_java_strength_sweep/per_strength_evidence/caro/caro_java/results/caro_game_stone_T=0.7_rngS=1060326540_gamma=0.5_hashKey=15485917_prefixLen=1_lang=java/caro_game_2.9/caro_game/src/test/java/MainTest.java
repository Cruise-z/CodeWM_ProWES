import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Call the entry point
        Main.main(new String[0]);
        // No assertion needed as it should simply return without exception
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: Create a new game instance with size 10
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls: Play nine interleaved moves forming a horizontal win for 'X'
        assertTrue(game.play(0, 0));
        assertTrue(game.play(1, 0));
        assertTrue(game.play(0, 1));
        assertTrue(game.play(1, 1));
        assertTrue(game.play(0, 2));
        assertTrue(game.play(1, 2));
        assertTrue(game.play(0, 3));
        assertTrue(game.play(1, 3));
        assertTrue(game.play(0, 4));

        // Expected: Winner should be 'X', no draw, history size 9, and first 5 cells in row 0 should be 'X'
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
        // Fixture: Create a new game instance with size 3
        Main.CaroGame game = new Main.CaroGame(3);

        // Calls: Make two plays, the second one invalid
        assertTrue(game.play(0, 0));
        assertFalse(game.play(0, 0));

        // Expected: Current player should be 'O', history size 1, getCell(0, 0) should be 'X', no winner
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }
}