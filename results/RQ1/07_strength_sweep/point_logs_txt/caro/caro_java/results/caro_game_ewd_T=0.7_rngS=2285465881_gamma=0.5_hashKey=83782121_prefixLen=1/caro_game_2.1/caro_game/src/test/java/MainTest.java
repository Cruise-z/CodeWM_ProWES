import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Ensure Main can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that game can be started and ended
        // Note: This test doesn't actually execute the game logic,
        // but ensures the basic flow works
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * Specifically tests that a move in an empty position is valid.
     */
    @Test
    public void testOneSmallCoreRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid when the board is empty
        assertTrue(rules.isValidMove(0, 0), 
            "A move at an empty position should be valid");
        
        // Test that a move at a position that's already occupied is invalid
        rules.makeMove(0, 0, 'X'); // Place a move
        assertFalse(rules.isValidMove(0, 0), 
            "A move at an occupied position should be invalid");
        
        // Test that moves outside the board boundaries are invalid
        assertFalse(rules.isValidMove(-1, 0), 
            "A move at a negative row index should be invalid");
        assertFalse(rules.isValidMove(0, -1), 
            "A move at a negative column index should be invalid");
        assertFalse(rules.isValidMove(3, 0), 
            "A move at a row index beyond the board should be invalid");
        assertFalse(rules.isValidMove(0, 3), 
            "A move at a column index beyond the board should be invalid");
    }
}