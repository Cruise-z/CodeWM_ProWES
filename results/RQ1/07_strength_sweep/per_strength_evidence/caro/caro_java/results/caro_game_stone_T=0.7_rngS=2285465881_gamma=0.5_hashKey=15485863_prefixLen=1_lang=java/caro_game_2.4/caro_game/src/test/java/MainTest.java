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
     * Ensures that moves within board boundaries and on empty positions are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a game instance to access rules
        Game game = new Game();
        
        // Create an empty board
        int[][] board = new int[19][19];
        
        // Create rules instance
        Rules rules = new Rules();
        
        // Test valid move (within bounds and on empty position)
        assertTrue(rules.isValidMove(board, 0, 0), "Move at (0,0) should be valid");
        
        // Test another valid move
        assertTrue(rules.isValidMove(board, 9, 9), "Move at (9,9) should be valid");
        
        // Test invalid move (out of bounds)
        assertFalse(rules.isValidMove(board, -1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(board, 19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, 19), "Move at (0,19) should be invalid");
        
        // Test invalid move (on occupied position)
        board[5][5] = 1; // Occupy position (5,5)
        assertFalse(rules.isValidMove(board, 5, 5), "Move at (5,5) should be invalid when occupied");
    }
}