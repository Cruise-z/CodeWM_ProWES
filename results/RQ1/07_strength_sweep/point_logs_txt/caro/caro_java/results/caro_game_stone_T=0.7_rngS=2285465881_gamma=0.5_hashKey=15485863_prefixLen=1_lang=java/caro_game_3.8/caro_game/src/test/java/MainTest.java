/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main application can start and end properly.
     */
    @Test
    public void testRuntimeWiring() {
        // Create an instance of the main class
        Main main = new Main();
        
        // Verify that we can instantiate the main class without exceptions
        assertNotNull(main, "Main class should be instantiable");
        
        // Since startGame and endGame don't have side effects in this test,
        // we just verify they can be called without throwing exceptions
        assertDoesNotThrow(() -> main.startGame(), "startGame should not throw exceptions");
        assertDoesNotThrow(() -> main.endGame(), "endGame should not throw exceptions");
    }

    /**
     * Tests one small core rule: move validation in the Rules class.
     * Specifically tests that a valid move is accepted.
     */
    @Test
    public void testValidMoveRule() {
        // Create an instance of the Rules class
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7) which should be accepted
        boolean isValid = rules.isValidMove(7, 7);
        
        assertTrue(isValid, "A move at position (7, 7) should be valid");
        
        // Test another valid move at position (0, 0)
        isValid = rules.isValidMove(0, 0);
        assertTrue(isValid, "A move at position (0, 0) should be valid");
        
        // Test an invalid move at an out-of-bounds position
        isValid = rules.isValidMove(-1, 5);
        assertFalse(isValid, "A move at position (-1, 5) should be invalid");
        
        // Test an invalid move at another out-of-bounds position
        isValid = rules.isValidMove(15, 5);
        assertFalse(isValid, "A move at position (15, 5) should be invalid");
    }
}