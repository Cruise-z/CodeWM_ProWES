
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {
    // testMainEntrypoint: Ensure main returns without exceptions or side effects.
    @Test
    public void testMainEntrypoint() {
        // Call the main method without arguments
        Main.main(new String[] {});
        // No assertions needed as the main method should simply exit cleanly
    }

    // testRowWinHorizontally: Test horizontal winning condition on 10x10 board.
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);
        // Place 'X' stones in a horizontal line
        assertTrue(game.play(0, 0));
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('X'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(0), game.getHistorySize());

        assertTrue(game.play(0, 0));  // 'O' move
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('O'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(1), game.getHistorySize());

        assertTrue(game.play(0, 1));
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('O'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(2), game.getHistorySize());

        assertTrue(game.play(0, 0));  // 'O' move
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('O'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(2), game.getHistorySize());

        assertTrue(game.play(0, 2));
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('O'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(3), game.getHistorySize());

        assertTrue(game.play(0, 0));  // 'O' move
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('O'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(3), game.getHistorySize());

        assertTrue(game.play(0, 3));
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('O'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(4), game.getHistorySize());

        assertTrue(game.play(0, 0));  // 'O' move
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('O'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(4), game.getHistorySize());

        assertTrue(game.play(0, 4));  // Winning 'X' move
        assertTrue(game.getWinner() == Character.valueOf('X'));
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('X'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(5), game.getHistorySize());

        // Verify the winning cells
        assertEquals('X', game.getCell(0, 0));
        assertEquals('X', game.getCell(0, 1));
        assertEquals('X', game.getCell(0, 2));
        assertEquals('X', game.getCell(0, 3));
        assertEquals('X', game.getCell(0, 4));

        // Verify subsequent move is not allowed after winning move
        assertFalse(game.play(0, 5));
    }

    // testInvalidMoveInvariance: Test that invalid moves (e.g., occupied) do not change game state.
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);
        // Place 'X' stone at (0,0) which should succeed
        assertTrue(game.play(0, 0));
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('X'), game.getCell(0, 0));
        assertEquals(Character.valueOf('O'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(1), game.getHistorySize());

        // Place 'O' stone at (0,0) which should be blocked
        assertFalse(game.play(0, 0));
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('X'), game.getCell(0, 0));
        assertEquals(Character.valueOf('O'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(1), game.getHistorySize());

        // Verify subsequent valid moves alter the game correctly
        assertTrue(game.play(0, 1));
        assertFalse(game.isDraw());
        assertEquals(Character.valueOf('O'), game.getCell(0, 0));
        assertEquals(Character.valueOf('X'), game.getCell(0, 1));
        assertEquals(Character.valueOf('X'), game.getCurrentPlayer());
        assertEquals(Integer.valueOf(2), game.getHistorySize());
    }
}