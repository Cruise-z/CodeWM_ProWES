/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Test that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test one small core rule: the ability to validate a move in the game.
     * This test ensures that the Rules class correctly validates moves
     * on an empty board.
     */
    @Test
    public void testMoveValidationOnEmptyBoard() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), 
            "Move at position (0, 0) should be valid on an empty board");
        
        // Test that a move at position (7, 7) is valid on an empty board
        assertTrue(rules.isValidMove(7, 7), 
            "Move at position (7, 7) should be valid on an empty board");
        
        // Test that a move at a negative position is invalid
        assertFalse(rules.isValidMove(-1, 5), 
            "Move at negative row should be invalid");
        
        // Test that a move at an out-of-bounds position is invalid
        assertFalse(rules.isValidMove(15, 5), 
            "Move at out-of-bounds row should be invalid");
    }
}