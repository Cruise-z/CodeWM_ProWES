import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainApplicationStartup() {
        // Just ensure the main method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Rules class.
     * Specifically tests that a valid move is correctly identified.
     */
    @Test
    public void testValidMoveDetection() {
        Rules rules = new Rules();
        
        // Test that a move at (0,0) is valid when the cell is empty
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid initially");
        
        // Make a move to occupy the cell
        rules.makeMove(0, 0, 'X');
        
        // Test that the same move is now invalid
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
    }
}