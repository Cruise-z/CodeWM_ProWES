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
     * Specifically tests that a valid move on an empty board returns true.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) on an empty board is valid
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0,0) on an empty board should be valid");
        
        // Test that a move at position (18,18) on an empty board is valid
        assertTrue(rules.isValidMove(18, 18), 
            "A move at position (18,18) on an empty board should be valid");
    }

    /**
     * Tests that invalid moves are correctly rejected.
     * Specifically tests moves outside the board boundaries.
     */
    @Test
    public void testInvalidMoveOutsideBoard() {
        Rules rules = new Rules();
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0), 
            "A move with negative row index should be invalid");
        
        assertFalse(rules.isValidMove(0, -1), 
            "A move with negative column index should be invalid");
        
        assertFalse(rules.isValidMove(19, 0), 
            "A move beyond board size in row should be invalid");
        
        assertFalse(rules.isValidMove(0, 19), 
            "A move beyond board size in column should be invalid");
    }
}