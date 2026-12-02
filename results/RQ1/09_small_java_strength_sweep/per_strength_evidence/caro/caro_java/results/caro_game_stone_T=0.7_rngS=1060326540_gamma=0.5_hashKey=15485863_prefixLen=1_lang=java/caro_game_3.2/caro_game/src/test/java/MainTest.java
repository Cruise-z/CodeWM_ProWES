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
        assertTrue(true); // This is a no-op demonstration, so just assert true to ensure it runs
    }

    @Test
    public void testRowWinHorizontally() {
        // Place 5 'X' in the first row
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

        assertTrue(caroGame.play(0, 0)); // First play should succeed
        assertFalse(caroGame.play(0, 0)); // Second play to the same spot should fail

        assertEquals('O', caroGame.getCurrentPlayer()); // Current player should be 'O'
        assertEquals(1, caroGame.getHistorySize()); // History should be 1
        assertEquals('X', caroGame.getCell(0, 0)); // Cell (0, 0) should be 'X'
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
}