/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can instantiate the main class
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that the game can be started (this test doesn't actually run the full game
        // as that would require more complex mocking, but we verify the structure)
        assertNotNull(main.game);
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that moves within bounds and on empty positions are valid.
     */
    @Test
    public void testMoveValidity() {
        // Create a game instance to access rules
        Game game = new Game();
        
        // Create a sample board (19x19)
        int[][] board = new int[19][19];
        
        // Test valid move (within bounds, on empty position)
        assertTrue(game.rules.isValidMove(board, 0, 0), "Move at (0,0) should be valid");
        
        // Test valid move at another position
        assertTrue(game.rules.isValidMove(board, 9, 9), "Move at (9,9) should be valid");
        
        // Fill a position and test that it's no longer valid
        board[5][5] = 1;
        assertFalse(game.rules.isValidMove(board, 5, 5), "Move at (5,5) should be invalid after being filled");
        
        // Test invalid move (out of bounds)
        assertFalse(game.rules.isValidMove(board, -1, 0), "Move at (-1,0) should be invalid");
        assertFalse(game.rules.isValidMove(board, 0, -1), "Move at (0,-1) should be invalid");
        assertFalse(game.rules.isValidMove(board, 19, 0), "Move at (19,0) should be invalid");
        assertFalse(game.rules.isValidMove(board, 0, 19), "Move at (0,19) should be invalid");
    }
}