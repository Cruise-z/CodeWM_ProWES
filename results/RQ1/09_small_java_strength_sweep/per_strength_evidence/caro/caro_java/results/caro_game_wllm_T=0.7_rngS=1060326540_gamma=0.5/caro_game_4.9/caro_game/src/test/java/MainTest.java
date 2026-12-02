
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

    // testRowWinHorizontally: Test winning horizontally by player X
    @Test
    public void testRowWinHorizontally() {
        // A02 = new CaroGame(10)
        Main.CaroGame game = new Main.CaroGame(10);
        // A05 = play(int row, int col), expect success for X
        assertTrue(game.play(0, 0));  // 'X' move
        assertTrue(game.play(1, 0));  // 'O' move
        assertTrue(game.play(0, 1));  // 'X' move
        assertTrue(game.play(1, 1));  // 'O' move
        assertTrue(game.play(0, 2));  // 'X' move
        assertTrue(game.play(1, 2));  // 'O' move
        assertTrue(game.play(0, 3));  // 'X' move
        assertTrue(game.play(1, 3));  // 'O' move
        assertTrue(game.play(0, 4));  // 'X' move (win)

        // A06 = getWinner(), expect 'X' as the winner
        assertEquals(Character.valueOf('X'), game.getWinner());
        // A09 = getHistorySize(), expect 9 moves total (each pair plus one winning move)
        assertEquals(9, game.getHistorySize());
        // A04 = getCurrentPlayer(), expect 'O' remains as current Player since game ended
        assertEquals('O', game.getCurrentPlayer());
        // A07 = isDraw(), expect no draw
        assertFalse(game.isDraw());
        // A08 = getCell(int row, int col), check the winning cells
        assertEquals('X', game.getCell(0, 0));
        assertEquals('X', game.getCell(0, 1));
        assertEquals('X', game.getCell(0, 2));
        assertEquals('X', game.getCell(0, 3));
        assertEquals('X', game.getCell(0, 4));
    }

    // testInvalidMoveInvariance: Test invariance in invalid moves (e.g., double-play)
    @Test
    public void testInvalidMoveInvariance() {
        // A02 = new CaroGame(3)
        Main.CaroGame game = new Main.CaroGame(3);
        // A05 = play(int row, int col), expect success for X
        assertTrue(game.play(0, 0));  // 'X' move
        // A05 = play(int row, int col), expect failure on repeated 'O' move to the same spot (occupied)
        assertFalse(game.play(0, 0));  // 'O' move fails due to cell being 'X'

        // A04 = getCurrentPlayer(), expect 'O' remains as current Player since failed move
        assertEquals('O', game.getCurrentPlayer());
        // A09 = getHistorySize(), expect 1 total valid moves (the one for 'X')
        assertEquals(1, game.getHistorySize());
        // A06 = getWinner(), expect no winners yet (just one move was made)
        assertEquals(null, game.getWinner());
        // A08 = getCell(int row, int col), check the occupied cell
        assertEquals('X', game.getCell(0, 0));
    }
}