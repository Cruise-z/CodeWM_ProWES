import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be initialized and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainApplicationInitialization() {
        // Since Main is a thin entrypoint, we just verify it doesn't throw exceptions
        // when instantiated and its main method is called
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the core rule: valid move validation.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a game instance to access rules
        Game game = new Game();
        
        // Create a simple board for testing
        int[][] board = new int[19][19];
        
        // Test valid move within bounds and empty position
        assertTrue(game.getRules().isValidMove(board, 0, 0), 
            "Move at (0,0) should be valid");
        
        // Test valid move at another position
        assertTrue(game.getRules().isValidMove(board, 18, 18), 
            "Move at (18,18) should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(game.getRules().isValidMove(board, -1, 0), 
            "Move at (-1,0) should be invalid");
        
        assertFalse(game.getRules().isValidMove(board, 0, -1), 
            "Move at (0,-1) should be invalid");
        
        assertFalse(game.getRules().isValidMove(board, 19, 0), 
            "Move at (19,0) should be invalid");
        
        assertFalse(game.getRules().isValidMove(board, 0, 19), 
            "Move at (0,19) should be invalid");
    }
}