
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.CaroGame caroGame10x10;
    private Main.CaroGame caroGame3x3;

    @BeforeEach
    public void setUp() {
        caroGame10x10 = new Main.CaroGame(10);
        caroGame3x3 = new Main.CaroGame(3);
    }

    @Test
    public void testRowWinHorizontally() {
        assertTrue(caroGame10x10.play(0, 0)); // X
        assertTrue(caroGame10x10.play(1, 0)); // O
        assertTrue(caroGame10x10.play(0, 1)); // X
        assertTrue(caroGame10x10.play(1, 1)); // O
        assertTrue(caroGame10x10.play(0, 2)); // X
        assertTrue(caroGame10x10.play(1, 2)); // O
        assertTrue(caroGame10x10.play(0, 3)); // X
        assertTrue(caroGame10x10.play(1, 3)); // O
        assertTrue(caroGame10x10.play(0, 4)); // X wins

        assertEquals(Character.valueOf('X'), caroGame10x10.getWinner());
        assertFalse(caroGame10x10.isDraw());
        assertEquals(9, caroGame10x10.getHistorySize());
        assertEquals('X', caroGame10x10.getCell(0, 0));
        assertEquals('X', caroGame10x10.getCell(0, 1));
        assertEquals('X', caroGame10x10.getCell(0, 2));
        assertEquals('X', caroGame10x10.getCell(0, 3));
        assertEquals('X', caroGame10x10.getCell(0, 4));
    }

    @Test
    public void testInvalidMoveInvariance() {
        assertTrue(caroGame3x3.play(0, 0)); // X
        assertFalse(caroGame3x3.play(0, 0)); // O tries but fails to play on same cell

        assertEquals('O', caroGame3x3.getCurrentPlayer());
        assertEquals(1, caroGame3x3.getHistorySize());
        assertEquals('X', caroGame3x3.getCell(0, 0));
        assertNull(caroGame3x3.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Ensures entry point runs without exceptions. Since main does nothing, this passes if no exceptions occur.
    }
}