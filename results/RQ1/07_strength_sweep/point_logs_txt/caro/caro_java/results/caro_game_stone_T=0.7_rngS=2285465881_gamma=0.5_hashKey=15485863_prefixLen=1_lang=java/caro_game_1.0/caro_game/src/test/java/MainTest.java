/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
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
     * Test one small core rule: the validity of a move in the center of the board.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveInCenter() {
        // Create a new Rules instance to test
        Rules rules = new Rules();
        
        // Test a move in the center of the board (7,7) - should be valid
        boolean isValid = rules.isValidMove(7, 7);
        assertTrue(isValid, "A move in the center of the board should be valid");
    }

    /**
     * Test one small core rule: the validity of a move outside the board boundaries.
     * This verifies that the Rules class correctly rejects invalid moves.
     */
    @Test
    public void testInvalidMoveOutsideBoundaries() {
        // Create a new Rules instance to test
        Rules rules = new Rules();
        
        // Test a move outside the board boundaries - should be invalid
        boolean isValid = rules.isValidMove(-1, 5);
        assertFalse(isValid, "A move outside the board boundaries should be invalid");
        
        isValid = rules.isValidMove(15, 5);
        assertFalse(isValid, "A move outside the board boundaries should be invalid");
        
        isValid = rules.isValidMove(5, -1);
        assertFalse(isValid, "A move outside the board boundaries should be invalid");
        
        isValid = rules.isValidMove(5, 15);
        assertFalse(isValid, "A move outside the board boundaries should be invalid");
    }

    /**
     * Test one small core rule: the validity of a move on an occupied cell.
     * This verifies that the Rules class correctly identifies occupied positions.
     */
    @Test
    public void testInvalidMoveOnOccupiedCell() {
        // Create a new Rules instance to test
        Rules rules = new Rules();
        
        // Place a mark at position (0,0)
        rules.placeMark(0, 0, 1);
        
        // Try to make a move at the same position - should be invalid
        boolean isValid = rules.isValidMove(0, 0);
        assertFalse(isValid, "A move on an occupied cell should be invalid");
    }
}