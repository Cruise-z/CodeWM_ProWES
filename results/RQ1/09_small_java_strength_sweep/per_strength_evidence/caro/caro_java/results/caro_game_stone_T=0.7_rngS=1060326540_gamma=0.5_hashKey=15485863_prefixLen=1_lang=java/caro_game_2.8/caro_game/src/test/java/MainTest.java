import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.CaroGame caroGame;

    @BeforeEach
    public void setUp() {
        caroGame = new Main.CaroGame(10);
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // The main method should return normally without exceptions
    }

    @Test
    public void testRowWinHorizontally() {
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
        caroGame = new Main.CaroGame(3);

        assertTrue(caroGame.play(0, 0));
        assertFalse(caroGame.play(0, 0));

        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals(null, caroGame.getWinner());
    }

    @Test
    public void testBoundsChecking() {
        caroGame = new Main.CaroGame(3);

        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(3, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, 3));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(3, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(0, 3));
    }

    @Test
    public void testDrawState() {
        caroGame = new Main.CaroGame(3);

        assertTrue(caroGame.play(0, 0));
        assertTrue(caroGame.play(1, 0));
        assertTrue(caroGame.play(0, 1));
        assertTrue(caroGame.play(1, 1));
        assertTrue(caroGame.play(2, 0));
        assertTrue(caroGame.play(2, 1));
        assertTrue(caroGame.play(2, 2));
        assertTrue(caroGame.play(1, 2));
        assertTrue(caroGame.play(0, 2));

        assertFalse(caroGame.isDraw());  // 'X' wins horizontally at the end

        caroGame.reset();

        assertTrue(caroGame.play(0, 0));
        assertTrue(caroGame.play(1, 0));
        assertTrue(caroGame.play(0, 1));
        assertTrue(caroGame.play(1, 1));
        assertTrue(caroGame.play(2, 0));
        assertTrue(caroGame.play(2, 1));
        assertTrue(caroGame.play(1, 2));
        assertTrue(caroGame.play(2, 2));
        assertTrue(caroGame.play(0, 2));

        assertTrue(caroGame.isDraw());
    }
}