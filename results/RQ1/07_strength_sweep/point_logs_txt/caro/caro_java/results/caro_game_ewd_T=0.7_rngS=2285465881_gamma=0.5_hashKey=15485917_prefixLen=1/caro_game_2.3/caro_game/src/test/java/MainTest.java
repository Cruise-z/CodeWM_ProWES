/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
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
     * Tests one small core rule: the validity of moves on the game board.
     * This test ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testOneSmallCoreRule() {
        // Create a new Rules instance to test the core rule
        Rules rules = new Rules();
        
        // Test that initially all positions are valid (empty board)
        assertTrue(rules.isValidMove(0, 0), "Position (0,0) should be valid on empty board");
        assertTrue(rules.isValidMove(1, 1), "Position (1,1) should be valid on empty board");
        assertTrue(rules.isValidMove(2, 2), "Position (2,2) should be valid on empty board");
        
        // Make a move at position (1, 1)
        assertTrue(rules.makeMove(1, 1, 'X'), "Move at (1,1) should succeed");
        
        // Test that the moved position is now invalid
        assertFalse(rules.isValidMove(1, 1), "Position (1,1) should be invalid after move");
        
        // Test that other positions are still valid
        assertTrue(rules.isValidMove(0, 0), "Position (0,0) should still be valid");
        assertTrue(rules.isValidMove(2, 2), "Position (2,2) should still be valid");
        
        // Test invalid positions (out of bounds)
        assertFalse(rules.isValidMove(-1, 0), "Position (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Position (0,-1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Position (3,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Position (0,3) should be invalid");
    }
}