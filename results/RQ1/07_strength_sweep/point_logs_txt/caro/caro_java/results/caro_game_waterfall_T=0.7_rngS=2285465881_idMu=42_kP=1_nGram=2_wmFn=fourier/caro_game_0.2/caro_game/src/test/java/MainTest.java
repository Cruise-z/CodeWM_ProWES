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
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of a move at position (0,0).
     * This verifies that the Rules class correctly identifies valid moves
     * on an empty board.
     */
    @Test
    public void testValidMoveAtOrigin() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that move at (0,0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), 
            "Move at (0,0) should be valid on an empty board");
    }

    /**
     * Tests that a move at a position outside the board boundaries is invalid.
     */
    @Test
    public void testInvalidMoveOutsideBoundaries() {
        Rules rules = new Rules();
        
        // Test that moves outside board boundaries are invalid
        assertFalse(rules.isValidMove(-1, 0), 
            "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), 
            "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), 
            "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), 
            "Move at (0,15) should be invalid");
    }

    /**
     * Tests that a move at an occupied position is invalid.
     */
    @Test
    public void testInvalidMoveOnOccupiedPosition() {
        Rules rules = new Rules();
        
        // Make a move to occupy position (1,1)
        rules.makeMove(1, 1);
        
        // Test that the same position is now invalid
        assertFalse(rules.isValidMove(1, 1), 
            "Move at (1,1) should be invalid after being occupied");
    }
}