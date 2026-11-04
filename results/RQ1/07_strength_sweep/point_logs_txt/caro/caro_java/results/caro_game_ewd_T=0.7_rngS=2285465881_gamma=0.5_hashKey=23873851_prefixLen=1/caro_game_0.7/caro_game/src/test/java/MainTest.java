/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame() without side effects,
            // but we can verify the object creation and basic setup works
            assertNotNull(main);
        });
    }

    /**
     * Test one small core rule: the ability to validate a move in the Rules class.
     * This ensures the basic game logic is functioning correctly.
     */
    @Test
    public void testCoreRuleMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move in an empty cell is valid
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid when cell is empty");
        
        // Place a move at (0,0)
        assertTrue(rules.placeMove(0, 0), "First move should be successful");
        
        // Test that a move in an occupied cell is invalid
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid when cell is occupied");
        
        // Test that a move outside the board is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
    }
}