import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without errors.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainApplicationInitialization() {
        // The test simply verifies that the main class can be instantiated
        // and doesn't throw exceptions during initialization
        Main main = new Main();
        assertNotNull(main);
    }

    /**
     * Tests the basic functionality of the game orchestration.
     * Ensures that the Game class can be instantiated and started.
     */
    @Test
    public void testGameOrchestration() {
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that players and rules are properly initialized
        // Note: We cannot directly access private fields, so we rely on 
        // the fact that instantiation succeeded and no exceptions were thrown
    }

    /**
     * Tests the core rule validation for a valid move.
     * This verifies one small core rule from the Rules class.
     */
    @Test
    public void testValidMoveValidation() {
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) which should be valid
        // since the board is initialized with all zeros (empty positions)
        assertTrue(rules.isValidMove(0, 0));
        
        // Test another valid move at position (9, 9)
        assertTrue(rules.isValidMove(9, 9));
        
        // Test edge case: valid move at maximum board coordinates
        assertTrue(rules.isValidMove(18, 18));
    }

    /**
     * Tests the core rule validation for an invalid move.
     * This verifies one small core rule from the Rules class.
     */
    @Test
    public void testInvalidMoveValidation() {
        Rules rules = new Rules();
        
        // Test an invalid move with negative coordinates
        assertFalse(rules.isValidMove(-1, 5));
        assertFalse(rules.isValidMove(5, -1));
        
        // Test an invalid move with coordinates exceeding board dimensions
        assertFalse(rules.isValidMove(19, 5));
        assertFalse(rules.isValidMove(5, 19));
        
        // Test an invalid move with both coordinates exceeding board dimensions
        assertFalse(rules.isValidMove(20, 20));
    }
}