
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {
    // A01: Test main method entrypoint
    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Since Main.main() does nothing according to the spec, we simply ensure no exceptions are thrown
    }

    // A02, A05, A06, A07, A09, A08, A04: Test row win horizontally
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);
        assertTrue(game.play(0, 0));  // 'X' moves to (0,0)
        assertTrue(game.play(1, 0));  // 'O' moves to (1,0)
        assertTrue(game.play(0, 1));  // 'X' moves to (0,1)
        assertTrue(game.play(1, 1));  // 'O' moves to (1,1)
        assertTrue(game.play(0, 2));  // 'X' moves to (0,2)
        assertTrue(game.play(1, 2));  // 'O' moves to (1,2)
        assertTrue(game.play(0, 3));  // 'X' moves to (0,3)
        assertTrue(game.play(1, 3));  // 'O' moves to (1,3)
        assertTrue(game.play(0, 4));  // 'X' moves to (0,4)

        assertEquals(Character.valueOf('X'), game.getWinner()); // 'X' wins the game
        assertFalse(game.isDraw()); // It should not be a draw
        assertEquals(9, game.getHistorySize()); // 9 successful moves have been recorded
        assertEquals('X', game.getCell(0, 0));  // Cell at (0,0) should be 'X'
        assertEquals('X', game.getCell(0, 1));  // Cell at (0,1) should be 'X'
        assertEquals('X', game.getCell(0, 2));  // Cell at (0,2) should be 'X'
        assertEquals('X', game.getCell(0, 3));  // Cell at (0,3) should be 'X'
        assertEquals('X', game.getCell(0, 4));  // Cell at (0,4) should be 'X'
    }

    // A02, A04, A09, A06, A08, A05, A04: Test invalid move invariance
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);
        assertTrue(game.play(0, 0));  // 'X' moves to (0,0)

        assertFalse(game.play(0, 0));  // 'O' tries to move to the already occupied (0,0), expecting false and state unchanged
        assertEquals('O', game.getCurrentPlayer()); // Current player should now be 'O' due to the failed move
        assertEquals(1, game.getHistorySize()); // History should remain at size of 1, due to the failed move
        assertEquals('X', game.getCell(0, 0));  // Cell at (0,0) should remain 'X', unchanged
        assertEquals(null, game.getWinner()); // No winner yet since game hasn't concluded in a win/draw yet
    }
}