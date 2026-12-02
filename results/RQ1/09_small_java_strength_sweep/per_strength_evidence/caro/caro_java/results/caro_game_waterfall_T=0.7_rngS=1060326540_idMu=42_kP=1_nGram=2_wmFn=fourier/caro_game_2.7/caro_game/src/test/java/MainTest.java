import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testRowWinHorizontally() {
        // Fixture
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls
        assertTrue(game.play(0, 0)); // X
        assertTrue(game.play(1, 0)); // O
        assertTrue(game.play(0, 1)); // X
        assertTrue(game.play(1, 1)); // O
        assertTrue(game.play(0, 2)); // X
        assertTrue(game.play(1, 2)); // O
        assertTrue(game.play(0, 3)); // X
        assertTrue(game.play(1, 3)); // O
        assertTrue(game.play(0, 4)); // X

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
        assertTrue(game.play(0, 0)); // X
        assertFalse(game.play(0, 0)); // O tries to play on the same spot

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
        // This test ensures that main() does not throw exceptions and leaves no side effects
    }
}