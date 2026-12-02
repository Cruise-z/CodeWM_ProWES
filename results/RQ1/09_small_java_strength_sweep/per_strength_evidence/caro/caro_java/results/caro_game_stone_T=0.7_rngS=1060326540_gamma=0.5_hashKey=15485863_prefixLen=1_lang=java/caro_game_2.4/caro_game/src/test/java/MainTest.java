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
        // No-op demonstration; ensure it runs without exceptions
    }

    @Test
    public void testRowWinHorizontally() {
        assertTrue(caroGame.play(0, 0)); // X
        assertTrue(caroGame.play(1, 0)); // O
        assertTrue(caroGame.play(0, 1)); // X
        assertTrue(caroGame.play(1, 1)); // O
        assertTrue(caroGame.play(0, 2)); // X
        assertTrue(caroGame.play(1, 2)); // O
        assertTrue(caroGame.play(0, 3)); // X
        assertTrue(caroGame.play(1, 3)); // O
        assertTrue(caroGame.play(0, 4)); // X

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

        assertTrue(caroGame.play(0, 0)); // X
        assertFalse(caroGame.play(0, 0)); // O

        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals(null, caroGame.getWinner());
    }

    @Test
    public void testBoundsChecking() {
        caroGame = new Main.CaroGame(3);

        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(3, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.play(0, 3));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(3, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, 3));
    }
}