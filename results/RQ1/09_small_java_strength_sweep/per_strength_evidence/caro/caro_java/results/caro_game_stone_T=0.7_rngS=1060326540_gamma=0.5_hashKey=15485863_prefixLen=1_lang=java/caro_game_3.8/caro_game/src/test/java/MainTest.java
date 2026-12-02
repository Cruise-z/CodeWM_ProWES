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
        assertTrue(caroGame.play(0, 0));
        assertTrue(caroGame.play(1, 0));
        assertTrue(caroGame.play(0, 1));
        assertTrue(caroGame.play(1, 1));
        assertTrue(caroGame.play(0, 2));
        assertTrue(caroGame.play(1, 2));
        assertTrue(caroGame.play(0, 3));
        assertTrue(caroGame.play(1, 3));
        assertTrue(caroGame.play(0, 4)); // This should result in a win for 'X'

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
        assertTrue(caroGame.play(0, 0)); // First play is valid
        assertFalse(caroGame.play(0, 0)); // Second play is invalid (cell already occupied)

        assertEquals('O', caroGame.getCurrentPlayer()); // Current player should be toggled to 'O'
        assertEquals(1, caroGame.getHistorySize()); // History should remain 1
        assertEquals('X', caroGame.getCell(0, 0)); // Cell should still be 'X'
        assertEquals(null, caroGame.getWinner()); // Winner should be null
    }

    @Test
    public void testBoardBounds() {
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(10, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> caroGame.getCell(0, 10));

        assertFalse(caroGame.play(-1, 0));
        assertFalse(caroGame.play(10, 0));
        assertFalse(caroGame.play(0, -1));
        assertFalse(caroGame.play(0, 10));
    }

    @Test
    public void testDrawState() {
        final int boardSize = 3;
        caroGame = new Main.CaroGame(boardSize); // Create a smaller board to force a quicker draw condition

        assertTrue(caroGame.play(0, 0)); // X
        assertTrue(caroGame.play(1, 0)); // O
        assertTrue(caroGame.play(0, 1)); // X
        assertTrue(caroGame.play(1, 1)); // O
        assertTrue(caroGame.play(2, 0)); // X
        assertTrue(caroGame.play(2, 1)); // O
        assertTrue(caroGame.play(1, 2)); // X
        assertTrue(caroGame.play(2, 2)); // O
        assertTrue(caroGame.play(0, 2)); // X - this should result in a draw condition

        assertFalse(caroGame.getWinner().isPresent());
        assertTrue(caroGame.isDraw());
    }

    @Test
    public void testResetFunctionality() {
        assertTrue(caroGame.play(0, 0));
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('O', caroGame.getCurrentPlayer());

        caroGame.reset();

        assertEquals('X', caroGame.getCurrentPlayer());
        assertEquals(0, caroGame.getHistorySize());
        assertEquals(' ', caroGame.getCell(0, 0));
        assertFalse(caroGame.getWinner().isPresent());
    }
}