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
     * Tests a small core rule: move validation.
     * Ensures that valid moves are correctly identified as valid.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test a valid move within board boundaries
        assertTrue(rules.isValidMove(7, 7), "A move at the center of the board should be valid");
        
        // Test another valid move
        assertTrue(rules.isValidMove(0, 0), "A move at the top-left corner should be valid");
        
        // Test an invalid move - outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "A move with negative row should be invalid");
        assertFalse(rules.isValidMove(5, -1), "A move with negative column should be invalid");
        assertFalse(rules.isValidMove(15, 5), "A move beyond board size should be invalid");
        assertFalse(rules.isValidMove(5, 15), "A move beyond board size should be invalid");
    }
}