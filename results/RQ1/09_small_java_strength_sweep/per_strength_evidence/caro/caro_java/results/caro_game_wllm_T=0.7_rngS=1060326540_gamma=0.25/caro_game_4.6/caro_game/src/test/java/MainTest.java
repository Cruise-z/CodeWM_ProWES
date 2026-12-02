
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // Call the main method and expect no exceptions
        Main.main(new String[0]);
    }

    @Test
    void testRowWinHorizontally() {
        // Setup: Create a 10x10 caro game board
        Main.CaroGame game = new Main.CaroGame(10);

        // Actions:
        // 'X' plays at (0,0)
        assertTrue(game.play(0, 0));
        // 'O' plays at (1,0)
        assertTrue(game.play(1, 0));
        // 'X' plays at (0,1)
        assertTrue(game.play(0, 1));
        // 'O' plays at (1,1)
        assertTrue(game.play(1, 1));
        // 'X' plays at (0,2)
        assertTrue(game.play(0, 2));
        // 'O' plays at (1,2)
        assertTrue(game.play(1, 2));
        // 'X' plays at (0,3)
        assertTrue(game.play(0, 3));
        // 'O' plays at (1,3)
        assertTrue(game.play(1, 3));
        // 'X' wins with play at (0,4)
        assertTrue(game.play(0, 4));

        // Verify:
        // Current player should remain 'X' as the winning player does not change on terminal move
        assertEquals('X', game.getCurrentPlayer());
        // History size should be 9 after all played moves
        assertEquals(9, game.getHistorySize());
        // Check the board state at the winning row, first 4 elements to ensure correctness
        for (int col = 0; col < 4; col++) {
            assertEquals('X', game.getCell(0, col));
        }
        // Check the winning cell
        assertEquals('X', game.getCell(0, 4));
        // Verify winner is 'X'
        assertNotNull(game.getWinner(), "There should be a winner");
        assertEquals(Character.valueOf('X'), game.getWinner(), "Winner should be X");
        // Verify game not draw after winner declaration
        assertFalse(game.isDraw(), "Game should have a winner hence not draw");
    }

    @Test
    void testInvalidMoveInvariance() {
        // Setup: Create a 3x3 caro game board
        Main.CaroGame game = new Main.CaroGame(3);

        // Actions:
        // 'X' first plays at (0,0)
        assertTrue(game.play(0, 0));
        // 'O' next tries to play at the already filled (0,0)
        assertFalse(game.play(0, 0));     // This play attempt should fail (return false)

        // Verify:
        // Current player should remain 'O' as the failed previous invalid play does not change it back to 'X'
        assertEquals('O', game.getCurrentPlayer());
        // History size should remain 1 as the failed previous invalid play does not increment it
        assertEquals(1, game.getHistorySize());
        // Verify board state at the already filled cell
        assertEquals('X', game.getCell(0, 0));
        // Verify game not over, hence winner null as the failed previous invalid play does not change it
        assertNull(game.getWinner(), "There should be no winner yet");

        // Additional invalid moves:
        // 'O' next tries to play at the already filled (0,0) again to check for remaining invariance
        assertFalse(game.play(0, 0));     // This play attempt should continue failing (return false)

        // Verify:
        // Current player should remain 'O' as the failed previous invalid play does not change it back to 'X'
        assertEquals('O', game.getCurrentPlayer());
        // History size should remain 1 as the failed previous invalid play does not increment it
        assertEquals(1, game.getHistorySize());
        // Verify board state at the already filled cell
        assertEquals('X', game.getCell(0, 0));
    }
}