/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // This test ensures that the runtime entry point works correctly
        // and that the game can be instantiated and started
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test one small core rule: the validity of moves on the board.
     * This verifies that the Rules class properly validates moves.
     */
    @Test
    public void testMoveValidity() {
        // Create a new game to access its rules
        Game game = new Game();
        
        // Create a simple 3x3 board for testing
        int[][] board = new int[3][3];
        
        // Initialize board with some values
        board[0][0] = 0; // Empty
        board[0][1] = 1; // Player 1 stone
        board[0][2] = 0; // Empty
        board[1][0] = 0; // Empty
        board[1][1] = 0; // Empty
        board[1][2] = 2; // Player 2 stone
        board[2][0] = 0; // Empty
        board[2][1] = 0; // Empty
        board[2][2] = 0; // Empty
        
        // Get the rules instance from the game
        Rules rules = game.getRules(); // This would need to be added to Game class
        
        // Test valid move (empty position)
        assertTrue(rules.isValidMove(board, 0, 0), "Position (0,0) should be valid");
        
        // Test invalid move (occupied position)
        assertFalse(rules.isValidMove(board, 0, 1), "Position (0,1) should be invalid (occupied)");
        
        // Test invalid move (out of bounds)
        assertFalse(rules.isValidMove(board, 3, 0), "Position (3,0) should be invalid (out of bounds)");
        
        // Test another invalid move (out of bounds)
        assertFalse(rules.isValidMove(board, 0, 3), "Position (0,3) should be invalid (out of bounds)");
    }
}