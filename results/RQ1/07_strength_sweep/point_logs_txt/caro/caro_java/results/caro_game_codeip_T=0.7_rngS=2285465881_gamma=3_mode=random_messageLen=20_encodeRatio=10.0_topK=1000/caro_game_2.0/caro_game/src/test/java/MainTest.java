/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Test that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame/endGame without mocking or
            // extensive setup, but we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: move validation in the Rules class.
     * Specifically tests that an invalid move (outside board boundaries) is correctly rejected.
     */
    @Test
    public void testMoveValidationInvalidCoordinates() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test invalid coordinates (negative values)
        assertFalse(rules.isValidMove(-1, 0, 1));
        assertFalse(rules.isValidMove(0, -1, 1));
        
        // Test invalid coordinates (beyond board limits)
        assertFalse(rules.isValidMove(19, 0, 1));
        assertFalse(rules.isValidMove(0, 19, 1));
        
        // Test valid coordinates
        assertTrue(rules.isValidMove(0, 0, 1));
        assertTrue(rules.isValidMove(9, 9, 2));
        assertTrue(rules.isValidMove(18, 18, 1));
    }
}