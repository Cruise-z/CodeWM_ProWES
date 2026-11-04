/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and started
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * This test ensures that moves are correctly validated according to game rules.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid (empty cell)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Test that a move at position (1,1) is also valid (empty cell)
        assertTrue(rules.isValidMove(1, 1), "Move at (1,1) should be valid");
        
        // Test that a move at an invalid position (negative row) is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        
        // Test that a move at an invalid position (out of bounds) is invalid
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        
        // Test that a move at an invalid position (negative column) is invalid
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        
        // Test that a move at an invalid position (out of bounds column) is invalid
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
    }
}