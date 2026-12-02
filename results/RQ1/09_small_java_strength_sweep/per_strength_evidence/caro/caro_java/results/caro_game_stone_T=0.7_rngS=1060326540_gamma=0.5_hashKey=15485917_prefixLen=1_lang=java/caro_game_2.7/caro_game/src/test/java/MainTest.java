import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // No expected exception or side effects
    }

    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);

        assertTrue(game.play(0, 0));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(1, 0));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(0, 1));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(1, 1));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(0, 2));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(1, 2));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(0, 3));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(1, 3));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());

        assertTrue(game.play(0, 4));
        assertFalse(game.isDraw());
        assertNotNull(game.getWinner());
        assertEquals(Character.valueOf('X'), game.getWinner());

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

        assertTrue(game.play(0, 0));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));

        assertFalse(game.play(0, 0));
        assertFalse(game.isDraw());
        assertNull(game.getWinner());
        assertEquals(1, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));

        assertEquals('O', game.getCurrentPlayer());
    }
}