
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);
        assertTrue(game.play(0, 0));  // X plays
        assertTrue(game.play(1, 0));  // O plays
        assertTrue(game.play(0, 1));  // X plays
        assertTrue(game.play(1, 1));  // O plays
        assertTrue(game.play(0, 2));  // X plays
        assertTrue(game.play(1, 2));  // O plays
        assertTrue(game.play(0, 3));  // X plays
        assertTrue(game.play(1, 3));  // O plays
        assertTrue(game.play(0, 4));  // X plays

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
        assertTrue(game.play(0, 0));  // X plays
        assertFalse(game.play(0, 0)); // O tries to play in the same spot, should fail

        assertEquals('O', game.getCurrentPlayer());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);  // This should run without any issues
        // No assertions needed as the method should simply return without side effects
    }
}