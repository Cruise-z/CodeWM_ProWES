import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Protocol-level tests covering core rules and entrypoint stability.
 */
class MainTest {

    /**
     * Tests that the Main.main entrypoint starts normally and returns without
     * throwing an exception or leaving observable side effects.
     */
    @Test
    void testMainEntrypoint() {
        try {
            Main.main(new String[0]);
            // Pass if the call completes without error.
        } catch (Exception e) {
            // Fail if the call raises an unhandled exception.
            throw new AssertionError("Main.main() unexpectedly raised an exception.");
        }
    }

    /**
     * Tests that a horizontal win condition is correctly detected when five
     * consecutive stones of the same color form a horizontal line. Verifies
     * post-win conditions such as winner identification and absence of draw.
     */
    @Test
    void testRowWinHorizontally() {
        final Main.CaroGame caroGame = new Main.CaroGame(10);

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

    /**
     * Tests that attempting to place a marker in an already occupied position is
     * correctly identified as invalid, and results in no change to the board,
     * player, or history size. Ensures the current player remains unchanged after the
     * attempted invalid move.
     */
    @Test
    void testInvalidMoveInvariance() {
        final Main.CaroGame caroGame = new Main.CaroGame(3);

        assertTrue(caroGame.play(0, 0));  // 'X'
        assertFalse(caroGame.play(0, 0)); // 'O' cannot play here, must fail
        assertEquals('O', caroGame.getCurrentPlayer());
        assertEquals(1, caroGame.getHistorySize());
        assertEquals('X', caroGame.getCell(0, 0));
        assertTrue(caroGame.getWinner() == null);
    }
}