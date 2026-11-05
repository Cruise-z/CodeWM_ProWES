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
        // Verify that Main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Tests one small core rule: valid move validation.
     * Ensures that moves within the board boundaries and on empty positions are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a mock board (19x19)
        int[][] board = new int[19][19];
        
        // Initialize the rules engine
        Rules rules = new Rules();
        
        // Test valid move within boundaries and on empty position
        assertTrue(rules.isValidMove(board, 0, 0), "Move at (0,0) should be valid");
        
        // Test valid move at another position
        assertTrue(rules.isValidMove(board, 9, 9), "Move at (9,9) should be valid");
        
        // Place a stone at (0,0)
        board[0][0] = 1;
        
        // Test invalid move - position already occupied
        assertFalse(rules.isValidMove(board, 0, 0), "Move at (0,0) should be invalid after occupation");
        
        // Test invalid move - out of bounds (negative)
        assertFalse(rules.isValidMove(board, -1, 0), "Move at (-1,0) should be invalid");
        
        // Test invalid move - out of bounds (too large)
        assertFalse(rules.isValidMove(board, 19, 0), "Move at (19,0) should be invalid");
    }
}