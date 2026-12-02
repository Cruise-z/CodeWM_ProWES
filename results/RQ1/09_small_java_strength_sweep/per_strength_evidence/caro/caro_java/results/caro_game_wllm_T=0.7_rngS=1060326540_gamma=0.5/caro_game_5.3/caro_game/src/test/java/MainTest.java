
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {
    // A01: Test main method entrypoint
    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Since Main.main() does nothing according to the spec, this test just confirms no exceptions are thrown
    }

    // A02, A05, A06, A07, A09, A08, A04: Test horizontal winning condition
    @Test
    public void testRowWinHorizontally() {
        Main.CaroGame game = new Main.CaroGame(10);
        assertTrue(game.play(0, 0));  // 'X' moves to 0,0
        assertTrue(game.play(1, 0));  // 'O' moves to 1,0
        assertTrue(game.play(0, 1));  // 'X' moves to 0,1
        assertTrue(game.play(1, 1));  // 'O' moves to 1,1
        assertTrue(game.play(0, 2));  // 'X' moves to 0,2
        assertTrue(game.play(1, 2));  // 'O' moves to 1,2
        assertTrue(game.play(0, 3));  // 'X' moves to 0,3
        assertTrue(game.play(1, 3));  // 'O' moves to 1,3
        assertTrue(game.play(0, 4));  // 'X' moves to 0,4
        assertEquals(Character.valueOf('X'), game.getWinner()); // 'X' wins the game horizontally
        assertFalse(game.isDraw());
        assertEquals(9, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertEquals('X', game.getCell(0, 1));
        assertEquals('X', game.getCell(0, 2));
        assertEquals('X', game.getCell(0, 3));
        assertEquals('X', game.getCell(0, 4));
    }

    // A02, A04, A05, A09, A06, A08: Test invariance against invalid moves (occupied)
    @Test
    public void testInvalidMoveInvariance() {
        Main.CaroGame game = new Main.CaroGame(3);
        assertTrue(game.play(0, 0));  // 'X' moves to 0,0 -> historySize == 1, currentPlayer 'O', cell(0,0) == 'X', winner null
        assertFalse(game.play(0, 0));  // 'O' tries to moves to 0,0 -> historySize == 1, currentPlayer 'O', cell(0,0) == 'X', winner null
        assertEquals('O', game.getCurrentPlayer());
        assertEquals('X', game.getCell(0, 0));
        assertEquals(null, game.getWinner());
        assertEquals(1, game.getHistorySize());
    }
}