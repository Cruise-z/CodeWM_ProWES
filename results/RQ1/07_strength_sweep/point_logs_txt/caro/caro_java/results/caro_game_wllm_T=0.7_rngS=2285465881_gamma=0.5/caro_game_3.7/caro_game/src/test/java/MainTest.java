import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main application can start
     * and that the game initializes correctly without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that the main class can be instantiated and run without exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main application failed to start: " + e.getMessage());
        }
    }

    /**
     * Tests one small core rule: validating that a move within the board
     * boundaries and on an empty cell is considered valid.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a Rules instance to test the validation logic
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) which should be valid
        boolean isValid = rules.isValidMove(0, 0);
        assertTrue("Move at (0, 0) should be valid", isValid);
        
        // Test another valid move at position (14, 14) which should also be valid
        isValid = rules.isValidMove(14, 14);
        assertTrue("Move at (14, 14) should be valid", isValid);
        
        // Place a mark at (0, 0) to make it invalid for future moves
        rules.placeMark(0, 0, 'X');
        
        // Test that the same position is now invalid after placing a mark
        isValid = rules.isValidMove(0, 0);
        assertFalse("Move at (0, 0) should be invalid after placing a mark", isValid);
    }
}