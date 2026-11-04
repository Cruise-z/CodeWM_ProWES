/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main class can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInstantiation() {
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the core rule validation for a valid move.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testValidMoveRule() {
        // Create a game instance to access rules
        Game game = new Game();
        
        // Create a simple board with some stones placed
        int[][] board = new int[19][19];
        board[9][9] = 1; // Place a stone for player 1
        board[9][10] = 2; // Place a stone for player 2
        
        // Create rules instance
        Rules rules = new Rules();
        
        // Test valid move - empty position
        assertTrue(rules.isValidMove(board, 0, 0), "Position (0,0) should be valid");
        
        // Test invalid move - occupied position
        assertFalse(rules.isValidMove(board, 9, 9), "Position (9,9) should be invalid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(board, -1, 0), "Position (-1,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, -1), "Position (0,-1) should be invalid");
        assertFalse(rules.isValidMove(board, 19, 0), "Position (19,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, 19), "Position (0,19) should be invalid");
    }
}