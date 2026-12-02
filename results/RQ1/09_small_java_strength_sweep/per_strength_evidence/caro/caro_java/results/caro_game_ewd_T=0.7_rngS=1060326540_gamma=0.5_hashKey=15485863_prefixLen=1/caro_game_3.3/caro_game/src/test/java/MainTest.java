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
        // The main method should return normally without exceptions, so no assertion needed.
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
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(10, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, 10));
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
        assertTrue(caroGame.play(0, 4));
        assertFalse(caroGame.play(1, 4)); // Attempt to play after game over should fail

        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertEquals('X', caroGame.getCurrentPlayer()); // Current player should remain the same
        assertEquals(9, caroGame.getHistorySize());
    }

    @Test
    public void testPlayAfterDraw() {
        int boardSize = 3;
        caroGame = new Main.CaroGame(boardSize);

        // Fill the board completely to force a draw
        assertTrue(caroGame.play(0, 0)); // X
        assertTrue(caroGame.play(0, 1)); // O
        assertTrue(caroGame.play(0, 2)); // X
        assertTrue(caroGame.play(1, 0)); // O
        assertTrue(caroGame.play(1, 1)); // X
        assertTrue(caroGame.play(1, 2)); // O
        assertTrue(caroGame.play(2, 0)); // X
        assertTrue(caroGame.play(2, 1)); // O
        assertTrue(caroGame.play(2, 2)); // X

        assertTrue(caroGame.isDraw());
        assertFalse(caroGame.play(2, 0)); // Attempt to play after game over should fail

        assertEquals('X', caroGame.getCurrentPlayer()); // Current player should remain the same
        assertEquals(9, caroGame.getHistorySize());
    }

    @Test
    public void testResetFunctionality() {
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

        caroGame.reset();

        assertEquals('X', caroGame.getCurrentPlayer());
        assertEquals(null, caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(0, caroGame.getHistorySize());
        assertEquals(' ', caroGame.getCell(0, 0));
        assertEquals(' ', caroGame.getCell(1, 0));
        assertEquals(' ', caroGame.getCell(2, 0));
        assertEquals(' ', caroGame.getCell(3, 0));
        assertEquals(' ', caroGame.getCell(4, 0));
        assertEquals(' ', caroGame.getCell(5, 0));
        assertEquals(' ', caroGame.getCell(6, 0));
        assertEquals(' ', caroGame.getCell(7, 0));
        assertEquals(' ', caroGame.getCell(8, 0));
        assertEquals(' ', caroGame.getCell(9, 0));
        assertEquals(' ', caroGame.getCell(0, 1));
        assertEquals(' ', caroGame.getCell(1, 1));
        assertEquals(' ', caroGame.getCell(2, 1));
        assertEquals(' ', caroGame.getCell(3, 1));
        assertEquals(' ', caroGame.getCell(4, 1));
        assertEquals(' ', caroGame.getCell(5, 1));
        assertEquals(' ', caroGame.getCell(6, 1));
        assertEquals(' ', caroGame.getCell(7, 1));
        assertEquals(' ', caroGame.getCell(8, 1));
        assertEquals(' ', caroGame.getCell(9, 1));
        assertEquals(' ', caroGame.getCell(0, 2));
        assertEquals(' ', caroGame.getCell(1, 2));
        assertEquals(' ', caroGame.getCell(2, 2));
        assertEquals(' ', caroGame.getCell(3, 2));
        assertEquals(' ', caroGame.getCell(4, 2));
        assertEquals(' ', caroGame.getCell(5, 2));
        assertEquals(' ', caroGame.getCell(6, 2));
        assertEquals(' ', caroGame.getCell(7, 2));
        assertEquals(' ', caroGame.getCell(8, 2));
        assertEquals(' ', caroGame.getCell(9, 2));
        assertEquals(' ', caroGame.getCell(0, 3));
        assertEquals(' ', caroGame.getCell(1, 3));
        assertEquals(' ', caroGame.getCell(2, 3));
        assertEquals(' ', caroGame.getCell(3, 3));
        assertEquals(' ', caroGame.getCell(4, 3));
        assertEquals(' ', caroGame.getCell(5, 3));
        assertEquals(' ', caroGame.getCell(6, 3));
        assertEquals(' ', caroGame.getCell(7, 3));
        assertEquals(' ', caroGame.getCell(8, 3));
        assertEquals(' ', caroGame.getCell(9, 3));
        assertEquals(' ', caroGame.getCell(0, 4));
        assertEquals(' ', caroGame.getCell(1, 4));
        assertEquals(' ', caroGame.getCell(2, 4));
        assertEquals(' ', caroGame.getCell(3, 4));
        assertEquals(' ', caroGame.getCell(4, 4));
        assertEquals(' ', caroGame.getCell(5, 4));
        assertEquals(' ', caroGame.getCell(6, 4));
        assertEquals(' ', caroGame.getCell(7, 4));
        assertEquals(' ', caroGame.getCell(8, 4));
        assertEquals(' ', caroGame.getCell(9, 4));
        assertEquals(' ', caroGame.getCell(0, 5));
        assertEquals(' ', caroGame.getCell(1, 5));
        assertEquals(' ', caroGame.getCell(2, 5));
        assertEquals(' ', caroGame.getCell(3, 5));
        assertEquals(' ', caroGame.getCell(4, 5));
        assertEquals(' ', caroGame.getCell(5, 5));
        assertEquals(' ', caroGame.getCell(6, 5));
        assertEquals(' ', caroGame.getCell(7, 5));
        assertEquals(' ', caroGame.getCell(8, 5));
        assertEquals(' ', caroGame.getCell(9, 5));
        assertEquals(' ', caroGame.getCell(0, 6));
        assertEquals(' ', caroGame.getCell(1, 6));
        assertEquals(' ', caroGame.getCell(2, 6));
        assertEquals(' ', caroGame.getCell(3, 6));
        assertEquals(' ', caroGame.getCell(4, 6));
        assertEquals(' ', caroGame.getCell(5, 6));
        assertEquals(' ', caroGame.getCell(6, 6));
        assertEquals(' ', caroGame.getCell(7, 6));
        assertEquals(' ', caroGame.getCell(8, 6));
        assertEquals(' ', caroGame.getCell(9, 6));
        assertEquals(' ', caroGame.getCell(0, 7));
        assertEquals(' ', caroGame.getCell(1, 7));
        assertEquals(' ', caroGame.getCell(2, 7));
        assertEquals(' ', caroGame.getCell(3, 7));
        assertEquals(' ', caroGame.getCell(4, 7));
        assertEquals(' ', caroGame.getCell(5, 7));
        assertEquals(' ', caroGame.getCell(6, 7));
        assertEquals(' ', caroGame.getCell(7, 7));
        assertEquals(' ', caroGame.getCell(8, 7));
        assertEquals(' ', caroGame.getCell(9, 7));
        assertEquals(' ', caroGame.getCell(0, 8));
        assertEquals(' ', caroGame.getCell(1, 8));
        assertEquals(' ', caroGame.getCell(2, 8));
        assertEquals(' ', caroGame.getCell(3, 8));
        assertEquals(' ', caroGame.getCell(4, 8));
        assertEquals(' ', caroGame.getCell(5, 8));
        assertEquals(' ', caroGame.getCell(6, 8));
        assertEquals(' ', caroGame.getCell(7, 8));
        assertEquals(' ', caroGame.getCell(8, 8));
        assertEquals(' ', caroGame.getCell(9, 8));
        assertEquals(' ', caroGame.getCell(0, 9));
        assertEquals(' ', caroGame.getCell(1, 9));
        assertEquals(' ', caroGame.getCell(2, 9));
        assertEquals(' ', caroGame.getCell(3, 9));
        assertEquals(' ', caroGame.getCell(4, 9));
        assertEquals(' ', caroGame.getCell(5, 9));
        assertEquals(' ', caroGame.getCell(6, 9));
        assertEquals(' ', caroGame.getCell(7, 9));
        assertEquals(' ', caroGame.getCell(8, 9));
        assertEquals(' ', caroGame.getCell(9, 9));
    }
}