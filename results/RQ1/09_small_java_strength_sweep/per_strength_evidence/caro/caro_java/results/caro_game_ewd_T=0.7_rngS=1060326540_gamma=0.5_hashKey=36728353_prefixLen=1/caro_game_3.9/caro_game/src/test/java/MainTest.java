import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame caroGame = new Main.CaroGame(10);

        assertTrue(caroGame.play(0, 0));  // 'X'
        assertTrue(caroGame.play(1, 0));  // 'O'
        assertTrue(caroGame.play(0, 1));  // 'X'
        assertTrue(caroGame.play(1, 1));  // 'O'
        assertTrue(caroGame.play(0, 2));  // 'X'
        assertTrue(caroGame.play(1, 2));  // 'O'
        assertTrue(caroGame.play(0, 3));  // 'X'
        assertTrue(caroGame.play(1, 3));  // 'O'
        assertTrue(caroGame.play(0, 4));  // 'X'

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

        assertTrue(caroGame.play(0, 0));  // 'X'
        assertFalse(caroGame.play(0, 0)); // 'O' tries to play on an occupied cell
        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals(null, caroGame.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]); // No-op demonstration or setup, should run without exceptions
    }
}