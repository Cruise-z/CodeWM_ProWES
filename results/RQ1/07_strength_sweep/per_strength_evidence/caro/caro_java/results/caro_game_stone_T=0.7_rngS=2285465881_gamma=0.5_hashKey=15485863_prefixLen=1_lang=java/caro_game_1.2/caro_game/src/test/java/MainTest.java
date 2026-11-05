/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main entry point can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply invoke the main method to ensure no exceptions occur
        Main.main(new String[]{});
    }

    /**
     * Test the core rule validation for a valid move.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7)
        boolean result = rules.isValidMove(7, 7, 1);
        
        // The move should be valid since the position is within bounds and unoccupied
        assertTrue(result, "A move at an unoccupied position within board boundaries should be valid");
    }

    /**
     * Test the core rule validation for an invalid move due to out of bounds.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test an invalid move at position (-1, 7) which is out of bounds
        boolean result = rules.isValidMove(-1, 7, 1);
        
        // The move should be invalid since the row is out of bounds
        assertFalse(result, "A move at an out-of-bounds position should be invalid");
    }

    /**
     * Test the core rule validation for an invalid move due to occupied position.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testInvalidMoveOccupiedPosition() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Make a move at position (7, 7) to occupy it
        rules.makeMove(7, 7, 1);
        
        // Test an invalid move at the same position (7, 7) which is now occupied
        boolean result = rules.isValidMove(7, 7, 2);
        
        // The move should be invalid since the position is already occupied
        assertFalse(result, "A move at an occupied position should be invalid");
    }
}