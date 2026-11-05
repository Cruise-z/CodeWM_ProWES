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
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that a move at position (0,0) on an empty board is valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new game instance
        Game game = new Game();
        
        // Create a fresh board (empty)
        int[][] board = new int[19][19];
        
        // Create rules instance
        Rules rules = new Rules();
        
        // Test that a move at (0,0) on an empty board is valid
        assertTrue(rules.isValidMove(board, 0, 0), 
            "Move at (0,0) on an empty board should be valid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(board, -1, 0), 
            "Move at (-1,0) should be invalid due to out of bounds");
        assertFalse(rules.isValidMove(board, 0, -1), 
            "Move at (0,-1) should be invalid due to out of bounds");
        assertFalse(rules.isValidMove(board, 19, 0), 
            "Move at (19,0) should be invalid due to out of bounds");
        assertFalse(rules.isValidMove(board, 0, 19), 
            "Move at (0,19) should be invalid due to out of bounds");
        
        // Test that a move on an occupied position is invalid
        board[0][0] = 1; // Occupy position (0,0)
        assertFalse(rules.isValidMove(board, 0, 0), 
            "Move at (0,0) should be invalid when already occupied");
    }
}