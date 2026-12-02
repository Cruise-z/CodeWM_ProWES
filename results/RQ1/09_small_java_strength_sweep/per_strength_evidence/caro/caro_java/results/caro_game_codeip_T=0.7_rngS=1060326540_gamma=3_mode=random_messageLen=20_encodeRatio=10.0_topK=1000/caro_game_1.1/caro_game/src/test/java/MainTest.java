import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testRowWinHorizontally() {
        // Fixture
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls
        assertTrue(game.play(0, 0));
        assertTrue(game.play(1, 0));
        assertTrue(game.play(0, 1));
        assertTrue(game.play(1, 1));
        assertTrue(game.play(0, 2));
        assertTrue(game.play(1, 2));
        assertTrue(game.play(0, 3));
        assertTrue(game.play(1, 3));
        assertTrue(game.play(0, 4));

        // Expected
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
        // Fixture
        Main.CaroGame game = new Main.CaroGame(3);

        // Calls
        assertTrue(game.play(0, 0));
        assertFalse(game.play(0, 0));

        // Expected
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        // Fixture: none

        // Calls
        Main.main(new String[0]);

        // Expected: main returns normally without exception; no observable persistent state assumed
        // This test is more about ensuring the main method does not throw exceptions
    }
}