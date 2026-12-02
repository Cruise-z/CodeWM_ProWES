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
        // The main method should return normally without any side effects.
        assertTrue(true, "main should return normally without exception.");
    }

    @Test
    public void testRowWinHorizontally() {
        assertFalse(caroGame.getWinner() != null, "No winner should be set initially.");

        assertTrue(caroGame.play(0, 0));
        assertFalse(caroGame.getWinner() != null);
        assertTrue(caroGame.play(1, 0));
        assertFalse(caroGame.getWinner() != null);
        assertTrue(caroGame.play(0, 1));
        assertFalse(caroGame.getWinner() != null);
        assertTrue(caroGame.play(1, 1));
        assertFalse(caroGame.getWinner() != null);
        assertTrue(caroGame.play(0, 2));
        assertFalse(caroGame.getWinner() != null);
        assertTrue(caroGame.play(1, 2));
        assertFalse(caroGame.getWinner() != null);
        assertTrue(caroGame.play(0, 3));
        assertFalse(caroGame.getWinner() != null);
        assertTrue(caroGame.play(1, 3));
        assertFalse(caroGame.getWinner() != null);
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
        Main.CaroGame smallGame = new Main.CaroGame(3);

        assertTrue(smallGame.play(0, 0));
        assertEquals('X', smallGame.getCurrentPlayer());

        assertFalse(smallGame.play(0, 0));
        assertEquals('O', smallGame.getCurrentPlayer());
        assertEquals(1, smallGame.getHistorySize());
        assertEquals('X', smallGame.getCell(0, 0));
        assertFalse(smallGame.getWinner() != null);
    }

    @Test
    public void testBoundsChecking() {
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(10, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, 10));
    }

    @Test
    public void testPlayInvalidCoordinates() {
        assertFalse(caroGame.play(-1, 0));
        assertFalse(caroGame.play(10, 0));
        assertFalse(caroGame.play(0, -1));
        assertFalse(caroGame.play(0, 10));
        assertEquals('X', caroGame.getCurrentPlayer());
    }

    @Test
    public void testPlayAfterWin() {
        assertTrue(caroGame.play(0, 0));
        assertTrue(caroGame.play(1, 0));
        assertTrue(caroGame.play(0, 1));
        assertTrue(caroGame.play(1, 1));
        assertTrue(caroGame.play(0, 2));
        assertTrue(caroGame.play(1, 2));
        assertTrue(caroGame.play(0, 3));
        assertTrue(caroGame.play(1, 3));
        assertTrue(caroGame.play(0, 4)); // X wins here

        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertFalse(caroGame.play(2, 0)); // Play after win, should fail
        assertEquals('X', caroGame.getCurrentPlayer()); // Current player should remain the same
        assertEquals(9, caroGame.getHistorySize()); // History should not increase
        assertEquals('X', caroGame.getCell(0, 0)); // Board should be unchanged
        assertEquals('X', caroGame.getCell(0, 1));
        assertEquals('X', caroGame.getCell(0, 2));
        assertEquals('X', caroGame.getCell(0, 3));
        assertEquals('X', caroGame.getCell(0, 4));
        assertFalse(caroGame.getWinner().equals(Character.valueOf('O'))); // Winner should be 'X' only
        assertFalse(caroGame.isDraw()); // Draw should be false
    }

    @Test
    public void testPlayAfterDraw() {
        Main.CaroGame smallGame = new Main.CaroGame(3);

        assertTrue(smallGame.play(0, 0)); // X
        assertTrue(smallGame.play(1, 0)); // O
        assertTrue(smallGame.play(2, 0)); // X
        assertTrue(smallGame.play(1, 1)); // O
        assertTrue(smallGame.play(1, 2)); // X
        assertTrue(smallGame.play(2, 1)); // O
        assertTrue(smallGame.play(2, 2)); // X
        assertTrue(smallGame.play(0, 1)); // O
        assertTrue(smallGame.play(0, 2)); // X

        assertTrue(smallGame.isDraw());
        assertFalse(smallGame.getWinner() != null);
        assertFalse(smallGame.play(0, 0)); // Play after draw, should fail
        assertEquals('X', smallGame.getCurrentPlayer()); // Current player should be 'X' as the last player was 'O'
        assertEquals(9, smallGame.getHistorySize()); // History should not increase
        assertEquals('X', smallGame.getCell(0, 0)); // Board should be unchanged
        assertEquals('O', smallGame.getCell(1, 0));
        assertEquals('X', smallGame.getCell(2, 0));
        assertEquals('O', smallGame.getCell(1, 1));
        assertEquals('X', smallGame.getCell(1, 2));
        assertEquals('O', smallGame.getCell(2, 1));
        assertEquals('X', smallGame.getCell(2, 2));
        assertEquals('O', smallGame.getCell(0, 1));
        assertEquals('X', smallGame.getCell(0, 2));
        assertFalse(smallGame.getWinner() != null); // Winner should be null
        assertTrue(smallGame.isDraw()); // Draw should be true
    }
}