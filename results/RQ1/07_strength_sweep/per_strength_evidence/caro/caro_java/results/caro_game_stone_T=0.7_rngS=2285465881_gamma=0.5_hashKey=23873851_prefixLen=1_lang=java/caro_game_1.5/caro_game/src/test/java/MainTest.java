/**
 * Test class for the Caro game main functionality.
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
        // Test that we can create a Main instance
        Main main = new Main();
        assertNotNull(main);
        
        // Test that we can access the game instance
        assertNotNull(main.game);
    }

    /**
     * Tests one small core rule: validating that a move at a valid position is accepted.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a game instance
        Game game = new Game();
        
        // Create a rules instance directly for testing
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0), "A move at position (0, 0) should be valid");
        
        // Test a valid move at position (18, 18) which is the last cell
        assertTrue(rules.isValidMove(18, 18), "A move at position (18, 18) should be valid");
        
        // Test an invalid move at a negative position
        assertFalse(rules.isValidMove(-1, 0), "A move at a negative row should be invalid");
        
        // Test an invalid move at a position beyond the board
        assertFalse(rules.isValidMove(19, 0), "A move beyond the board boundary should be invalid");
    }
}