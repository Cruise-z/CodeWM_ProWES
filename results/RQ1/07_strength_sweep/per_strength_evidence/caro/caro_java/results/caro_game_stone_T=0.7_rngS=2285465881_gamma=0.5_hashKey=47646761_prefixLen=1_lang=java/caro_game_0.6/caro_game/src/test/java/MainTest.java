/**
 * Test class for the Caro game main entry point.
 * This test verifies the basic runtime wiring and a small core rule.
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
        // Test that Main can be instantiated and run without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame and endGame without more complex mocking
            // But we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests a small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds and on empty positions are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance to test the move validation
        Rules rules = new Rules();
        
        // Test a valid move - within board boundaries and on an empty position
        assertTrue(rules.isValidMove(7, 7), "A move at the center of the board should be valid");
        
        // Test another valid move - corner position
        assertTrue(rules.isValidMove(0, 0), "A move at the top-left corner should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 5), "A move with negative row should be invalid");
        assertFalse(rules.isValidMove(5, 15), "A move with column exceeding board size should be invalid");
        
        // Test invalid move - occupied position
        rules.placeStone(7, 7, 1); // Place a stone at position (7,7)
        assertFalse(rules.isValidMove(7, 7), "A move at an occupied position should be invalid");
    }
}