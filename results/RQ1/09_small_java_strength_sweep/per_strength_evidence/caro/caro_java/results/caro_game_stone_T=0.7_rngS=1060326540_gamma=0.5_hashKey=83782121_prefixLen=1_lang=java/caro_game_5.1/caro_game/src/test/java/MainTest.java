import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame caroGame = new Main.CaroGame(10);

        assertTrue(caroGame.play(0, 0));
        assertTrue(caroGame.play(1, 0));
        assertTrue(caroGame.play(0, 1));
        assertTrue(caroGame.play(1, 1));
        assertTrue(caroGame.play(0, 2));
        assertTrue(caroGame.play(1, 2));
        assertTrue(caroGame.play(0, 3));
        assertTrue(caroGame.play(1, 3));
        assertTrue(caroGame.play(0, 4));

        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(9, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals('X', caroGame.getCell(0, 1));
        assertEquals('X', caroGame.getCell(0, 2));
        assertEquals('X', caroGame.getCell(0, 3));
        assertEquals('X', caroGame.getCell(0, 4));
    }

    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame caroGame = new Main.CaroGame(3);

        assertTrue(caroGame.play(0, 0));
        assertFalse(caroGame.play(0, 0));

        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertNull(caroGame.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);  // Should return normally
        // No assertions needed since main is supposed to be a no-op
    }
}