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
        assertTrue(true); // This serves as a simple placeholder for ensuring no exceptions occur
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
        assertEquals('O', caroGame.getCurrentPlayer()); // Current player should remain the mover after a win
    }

    @Test
    public void testInvalidMoveInvariance() {
        caroGame = new Main.CaroGame(3);

        assertTrue(caroGame.play(0, 0)); // X
        assertFalse(caroGame.play(0, 0)); // O, attempts to play at an occupied cell

        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals(null, caroGame.getWinner());
    }

    @Test
    public void testBoardSizeConstructorException() {
        assertThrows(IllegalArgumentException.class, () -> new Main.CaroGame(0));
        assertThrows(IllegalArgumentException.class, () -> new Main.CaroGame(-1));
        assertThrows(IllegalArgumentException.class, () -> new Main.CaroGame(11));
    }

    @Test
    public void testBoundsCheckingGetCell() {
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(10, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, 10));
    }

    @Test
    public void testBoundsCheckingPlay() {
        assertFalse(caroGame.play(-1, 0));
        assertFalse(caroGame.play(10, 0));
        assertFalse(caroGame.play(0, -1));
        assertFalse(caroGame.play(0, 10));
        assertEquals('X', caroGame.getCurrentPlayer());
    }

    @Test
    public void testAlternatingTurnsAndReset() {
        assertTrue(caroGame.play(1, 1));
        assertEquals('O', caroGame.getCurrentPlayer());

        assertTrue(caroGame.play(2, 2));
        assertEquals('X', caroGame.getCurrentPlayer());

        assertTrue(caroGame.reset());
        assertEquals('X', caroGame.getCurrentPlayer());
        assertEquals(null, caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(0, caroGame.getHistorySize());
    }

    @Test
    public void testDrawState() {
        int boardSize = 3;
        caroGame = new Main.CaroGame(boardSize);

        assertTrue(caroGame.play(0, 0)); // X
        assertTrue(caroGame.play(0, 1)); // O
        assertTrue(caroGame.play(1, 0)); // X
        assertTrue(caroGame.play(1, 1)); // O
        assertTrue(caroGame.play(2, 0)); // X
        assertTrue(caroGame.play(1, 2)); // O
        assertTrue(caroGame.play(2, 1)); // X
        assertTrue(caroGame.play(2, 2)); // O
        assertTrue(caroGame.play(0, 2)); // X

        assertFalse(caroGame.isDraw()); // Last move wins for X, so it's not a draw

        assertTrue(caroGame.reset());
        assertTrue(caroGame.play(0, 0)); // X
        assertTrue(caroGame.play(0, 1)); // O
        assertTrue(caroGame.play(1, 0)); // X
        assertTrue(caroGame.play(1, 1)); // O
        assertTrue(caroGame.play(2, 0)); // X
        assertTrue(caroGame.play(1, 2)); // O
        assertTrue(caroGame.play(2, 1)); // X
        assertTrue(caroGame.play(2, 2)); // O
        assertTrue(caroGame.play(0, 2)); // X

        assertFalse(caroGame.reset());
        assertTrue(caroGame.play(0, 0)); // X
        assertTrue(caroGame.play(1, 0)); // O
        assertTrue(caroGame.play(2, 0)); // X
        assertTrue(caroGame.play(0, 1)); // O
        assertTrue(caroGame.play(1, 1)); // X
        assertTrue(caroGame.play(2, 1)); // O
        assertTrue(caroGame.play(0, 2)); // X
        assertTrue(caroGame.play(1, 2)); // O
        assertTrue(caroGame.play(2, 2)); // X

        assertTrue(caroGame.isDraw()); // Board is now full with no winner
        assertEquals('X', caroGame.getCurrentPlayer()); // Current player should remain the last mover after a draw
        assertEquals('X', caroGame.getWinner()); // Winner is still null, indicating no winner
        assertEquals(9, caroGame.getHistorySize());
    }
}