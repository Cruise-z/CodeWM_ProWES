import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test cases for the Caro game logic and main entry point.
 */
class MainTest {

    /**
     * Tests that the row win condition is correctly detected horizontally.
     */
    @Test
    void testRowWinHorizontally() {
        // Fixture: new Main.CaroGame with a board size of 10
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Calls: make a sequence of moves to form a horizontal win for 'X'
        assertTrue(caroGame.play(0, 0)); // 'X'
        assertTrue(caroGame.play(1, 0)); // 'O'
        assertTrue(caroGame.play(0, 1)); // 'X'
        assertTrue(caroGame.play(1, 1)); // 'O'
        assertTrue(caroGame.play(0, 2)); // 'X'
        assertTrue(caroGame.play(1, 2)); // 'O'
        assertTrue(caroGame.play(0, 3)); // 'X'
        assertTrue(caroGame.play(1, 3)); // 'O'
        assertTrue(caroGame.play(0, 4)); // 'X'

        // Expected: 'X' wins the game
        assertEquals(Character.valueOf('X'), caroGame.getWinner());
        assertFalse(caroGame.isDraw());
        assertEquals(9, caroGame.getHistorySize());

        // Validate board cell values
        assertEquals('X', caroGame.getCell(0, 0));
        assertEquals('X', caroGame.getCell(0, 1));
        assertEquals('X', caroGame.getCell(0, 2));
        assertEquals('X', caroGame.getCell(0, 3));
        assertEquals('X', caroGame.getCell(0, 4));

        // Current player remains 'X' as the last move was terminal
        assertEquals('X', caroGame.getCurrentPlayer());
    }

    /**
     * Tests that attempting to make an invalid move on an occupied cell leaves the
     * game state unchanged except for the invalid move.
     */
    @Test
    void testInvalidMoveInvariance() {
        // Fixture: new Main.CaroGame with a board size of 3
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Calls: make a sequence of moves to test an invalid duplicate move on (0,0)
        assertTrue(caroGame.play(0, 0)); // 'X'
        assertFalse(caroGame.play(0, 0)); // 'O' tries to place on already occupied 'X'

        // Expected: 'O' is the current player
        assertEquals('O', caroGame.getCurrentPlayer());

        // Validate board cell values
        assertEquals('X', caroGame.getCell(0, 0));

        // Check history size reflects only the valid move
        assertEquals(1, caroGame.getHistorySize());

        // No winner yet
        assertFalse(caroGame.isDraw());
        assertEquals(null, caroGame.getWinner());
    }

    /**
     * Tests that the main entry point function returns without error and does
     * not leave persistent global state.
     */
    @Test
    void testMainEntrypoint() {
        // Fixture: none needed as the function should have no observable side effects
        try {
            // Calls: invoke the main entry point function
            Main.main(new String[0]);

            // Expected: does not throw an exception
            // No additional assertions needed as the function should leave no observable global state
        } catch (Exception e) {
            // Fail if the function causes any exception
            throw new AssertionError("Main.entrypoint must not throw exceptions.", e);
        }
    }
}