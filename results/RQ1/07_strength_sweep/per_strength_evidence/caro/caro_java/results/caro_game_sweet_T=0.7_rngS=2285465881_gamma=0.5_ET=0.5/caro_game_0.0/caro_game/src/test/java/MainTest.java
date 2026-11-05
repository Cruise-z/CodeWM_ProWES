/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Test that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame and endGame without mocking
            // But we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests a small core rule: the validity of a move on the game board.
     * Specifically tests that an empty position is valid and an occupied position is invalid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test that a move at an empty position is valid
        assertTrue(rules.isValidMove(0, 0, 'X'), 
                   "A move at an empty position should be valid");
        
        // Place a symbol at position (0, 0)
        rules.placeSymbol(0, 0, 'X');
        
        // Test that a move at the same position is now invalid
        assertFalse(rules.isValidMove(0, 0, 'O'), 
                    "A move at an occupied position should be invalid");
        
        // Test that a move at a position outside the board is invalid
        assertFalse(rules.isValidMove(-1, 0, 'X'), 
                    "A move at a negative row index should be invalid");
        assertFalse(rules.isValidMove(0, -1, 'X'), 
                    "A move at a negative column index should be invalid");
        assertFalse(rules.isValidMove(20, 0, 'X'), 
                    "A move at a row index beyond board size should be invalid");
        assertFalse(rules.isValidMove(0, 20, 'X'), 
                    "A move at a column index beyond board size should be invalid");
    }
}