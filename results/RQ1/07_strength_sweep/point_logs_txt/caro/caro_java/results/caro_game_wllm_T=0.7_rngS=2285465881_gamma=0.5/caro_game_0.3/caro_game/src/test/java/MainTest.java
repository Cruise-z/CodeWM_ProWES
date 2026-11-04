/**
 * Test class for the Caro game main entry point.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main method can be called
     * without throwing exceptions and that the game starts and ends properly.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // This test mainly ensures that the runtime entry point works correctly
        // and doesn't throw any exceptions during startup and shutdown
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        }, "Main method should execute without throwing exceptions");
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds are valid and moves outside
     * bounds are invalid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a Rules instance to test the move validation logic
        Rules rules = new Rules();
        
        // Test valid moves within the board boundaries
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(7, 7), "Move at (7,7) should be valid");
        assertTrue(rules.isValidMove(14, 14), "Move at (14,14) should be valid");
        
        // Test invalid moves outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Test that placing a piece makes the cell occupied and subsequent moves there invalid
        assertTrue(rules.placePiece(0, 0), "First move at (0,0) should succeed");
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after placing a piece");
    }
}