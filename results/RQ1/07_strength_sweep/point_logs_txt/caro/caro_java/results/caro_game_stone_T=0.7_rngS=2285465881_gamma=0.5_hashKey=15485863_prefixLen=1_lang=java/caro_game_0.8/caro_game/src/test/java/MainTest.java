/**
 * Protocol-level test for the Caro game.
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
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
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
        
        // Test that a move at (0,0) is valid on an empty board
        boolean isValid = rules.isValidMove(0, 0);
        assertTrue(isValid, "Move at (0,0) should be valid on an empty board");
    }
}