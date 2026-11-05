/**
 * Test class for the Caro game main entry point and core functionality.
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
        // Test that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of a move on the board.
     * This ensures the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move in the center of the board is valid (should be empty initially)
        assertTrue(rules.isValidMove(7, 7), "Center position (7,7) should be valid initially");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 5), "Position (-1,5) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(15, 5), "Position (15,5) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(5, -1), "Position (5,-1) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(5, 15), "Position (5,15) should be invalid (out of bounds)");
        
        // Test that placing a move makes the position invalid for future moves
        rules.makeMove(7, 7, 1); // Player 1 makes a move at (7,7)
        assertFalse(rules.isValidMove(7, 7), "Position (7,7) should be invalid after a move is made");
    }
}