import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainApplicationStartup() {
        // This test ensures that the Main class can be instantiated and its main method runs
        // without throwing exceptions, verifying basic runtime wiring
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Rules class to ensure core game rules work.
     * Specifically tests that a move is valid when the cell is empty.
     */
    @Test
    public void testRulesValidMove() {
        // Create a new Rules instance to test
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid when the cell is empty
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid when cell is empty");
        
        // Test that a move at position (7, 7) is valid when the cell is empty
        assertTrue(rules.isValidMove(7, 7), "Move at (7, 7) should be valid when cell is empty");
        
        // Test that a move at a negative coordinate is invalid
        assertFalse(rules.isValidMove(-1, 5), "Move at (-1, 5) should be invalid");
        
        // Test that a move at an out-of-bounds coordinate is invalid
        assertFalse(rules.isValidMove(15, 5), "Move at (15, 5) should be invalid");
    }
}