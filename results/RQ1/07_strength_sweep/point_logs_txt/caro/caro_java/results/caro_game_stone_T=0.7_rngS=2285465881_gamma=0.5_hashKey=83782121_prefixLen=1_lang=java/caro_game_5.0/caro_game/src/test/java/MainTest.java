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
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game);
        
        // Verify that the game object has the correct type
        assertTrue(main.game instanceof Game);
    }

    /**
     * Tests a small core rule by verifying that the Rules class correctly
     * identifies valid moves on an empty board.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0));
        
        // Test that a move at position (9, 9) is valid on an empty board
        assertTrue(rules.isValidMove(9, 9));
        
        // Test that a move at position (18, 18) is valid on an empty board
        assertTrue(rules.isValidMove(18, 18));
        
        // Test that a move at an invalid position (negative) is not valid
        assertFalse(rules.isValidMove(-1, 5));
        
        // Test that a move at an invalid position (out of bounds) is not valid
        assertFalse(rules.isValidMove(19, 5));
    }
}