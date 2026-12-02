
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
        assertFalse(game.play(1, 0)); // This play does not affect the result for X
        // 'X' plays at (0,1)
        assertTrue(game.play(0, 1));
        // 'O' plays at (1,1)
        assertFalse(game.play(1, 1)); // This play does not affect the result for X
        // 'X' plays at (0,2)
        assertTrue(game.play(0, 2));
        // 'O' plays at (1,2)
        assertFalse(game.play(1, 2)); // This play does not affect the result for X
        // 'X' plays at (0,3)
        assertTrue(game.play(0, 3));
        // 'O' plays at (1,3)
        assertFalse(game.play(1, 3)); // This play does not affect the result for X
        // 'X' wins with play at (0,4)
        assertTrue(game.play(0, 4));

        // Verification
        // Check the winning conditions
        assertEquals(Character.valueOf('X'), game.getWinner(), "Winner expected to be X");
        assertFalse(game.isDraw(), "No Draw expected as X wins");
        // History of the moves should be 9
        assertEquals(9, game.getHistorySize(), "History size incorrect after successful plays");
        // Verify board contents for X
        for (int col = 0; col < 5; col++) {
            assertEquals('X', game.getCell(0, col), String.format("Invalid symbol at board[0][%d]. Should be X", col));
        }
    }

    @Test
    void testInvalidMoveInvariance() {
        // Setup: Create a 3x3 caro game board
        Main.CaroGame game = new Main.CaroGame(3);

        // Actions:
        // 'X' first plays at (0,0)
        assertTrue(game.play(0, 0));
        // 'O' tries to play at the already filled (0,0)
        assertFalse(game.play(0, 0));
        
        // Verification
        // Current player should remain O as the second play at the filled cell was invalid
        assertEquals('O', game.getCurrentPlayer(), "Current Player remained the same after Invalid move");
        // History of the moves should only reflect one successful play at the start
        assertEquals(1, game.getHistorySize(), "History size incorrect after first valid play");
        // Verify board content at the filled and untouched places
        for (int col = 0; col < game.getSize(); col++) {
            for (int row = 0; row < game.getSize(); row++) {
                char expectedSymbol = (col == 0 && row == 0) ? 'X' : ' ';
                assertEquals(expectedSymbol, game.getCell(row, col), String.format("Invalid symbol at board[%d][%d]. Should reflect '%c'", col, row, expectedSymbol));
            }
        }
        // No winner yet
        assertNull(game.getWinner(), "No winner yet detected after first invalid play attempt");
    }
}