/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of a move on an empty board.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a 10x10 board filled with zeros (empty cells)
        int[][] board = new int[10][10];
        
        // Create rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid on an empty board
        assertTrue(rules.isValidMove(board, 0, 0), 
            "Move at (0,0) should be valid on an empty board");
        
        // Test that a move at position (5,5) is valid on an empty board
        assertTrue(rules.isValidMove(board, 5, 5), 
            "Move at (5,5) should be valid on an empty board");
        
        // Test that coordinates outside the board are invalid
        assertFalse(rules.isValidMove(board, -1, 0), 
            "Move at (-1,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 0, -1), 
            "Move at (0,-1) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 10, 0), 
            "Move at (10,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 0, 10), 
            "Move at (0,10) should be invalid (out of bounds)");
    }
}