import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This tests that Main.main() can be called without throwing exceptions
        Main.main(new String[0]);
        // No persistent state is checked here as Main.main() is expected to perform no side effects
    }

    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);
        // Interleaving moves between players to create a win scenario for 'X'
        assertTrue(game.play(0, 0));
        game.play(1, 0);
        assertTrue(game.play(0, 1));
        game.play(1, 1);
        assertTrue(game.play(0, 2));
        game.play(1, 2);
        assertTrue(game.play(0, 3));
        game.play(1, 3);
        assertTrue(game.play(0, 4));

        // Assertions for the win scenario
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
        Main.CaroGame game = new Main.CaroGame(3);

        // Valid first move
        assertTrue(game.play(0, 0));
        // Invalid move to the same cell
        assertFalse(game.play(0, 0));

        // Assertions for the invariance test
        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }

}