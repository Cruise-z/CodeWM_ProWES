/**
 * Test class for the Caro game protocol.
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
    public void testRuntimeWiring() {
        // Verify that the main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that the game instance is properly initialized
        // Note: We cannot directly access the private game field,
        // but we can verify through the startGame method
        assertDoesNotThrow(() -> {
            // This should not throw any exception
            main.game = new Game();
            main.game.startGame();
        });
    }

    /**
     * Tests one small core rule: validating a move on the board.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), 
            "Move at center (7,7) should be valid");
        
        // Test an invalid move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 5), 
            "Move at (-1,5) should be invalid due to negative row");
        
        assertFalse(rules.isValidMove(5, 15), 
            "Move at (5,15) should be invalid due to out-of-bounds column");
        
        // Test an invalid move on an occupied position
        // First, place a mark at position (0,0)
        rules.placeMark(0, 0, 1);
        
        // Now try to make a move at the same position
        assertFalse(rules.isValidMove(0, 0), 
            "Move at (0,0) should be invalid since it's occupied");
    }
}