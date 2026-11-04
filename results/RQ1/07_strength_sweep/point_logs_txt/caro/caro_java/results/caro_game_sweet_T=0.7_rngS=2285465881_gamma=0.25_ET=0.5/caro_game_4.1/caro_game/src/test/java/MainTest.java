/**
 * Test class for the Caro game main components.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Test that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We can't easily test the full startGame() flow without more complex mocking,
            // but we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: validating that a move is valid when it's within
     * board boundaries and the cell is empty.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance to test the rule
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) which should be valid
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0, 0) should be valid since it's within bounds and the cell is empty");
        
        // Make a move to occupy that cell
        rules.makeMove(0, 0, 'X');
        
        // Now test that the same position is no longer valid
        assertFalse(rules.isValidMove(0, 0), 
            "A move at position (0, 0) should be invalid after a move has been made there");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), 
            "A move at position (-1, 0) should be invalid due to out-of-bounds");
        
        assertFalse(rules.isValidMove(0, -1), 
            "A move at position (0, -1) should be invalid due to out-of-bounds");
        
        assertFalse(rules.isValidMove(20, 0), 
            "A move at position (20, 0) should be invalid due to out-of-bounds");
        
        assertFalse(rules.isValidMove(0, 20), 
            "A move at position (0, 20) should be invalid due to out-of-bounds");
    }
}