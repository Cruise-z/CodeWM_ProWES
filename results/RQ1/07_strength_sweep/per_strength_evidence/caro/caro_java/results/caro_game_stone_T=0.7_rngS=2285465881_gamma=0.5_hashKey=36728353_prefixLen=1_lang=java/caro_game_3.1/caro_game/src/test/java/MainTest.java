/**
 * Test class for the Caro game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that the Main class can be instantiated
        Main main = new Main();
        assertNotNull(main, "Main instance should not be null");
        
        // Verify that the Game instance is properly initialized
        // Note: We cannot directly access the private field, but we can verify
        // that the startGame method runs without throwing an exception
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
        }, "Starting the game should not throw an exception");
    }

    /**
     * Tests one small core rule: valid move validation.
     * This ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid moves within board boundaries
        assertTrue(rules.isValidMove(7, 7), "Center position should be valid");
        assertTrue(rules.isValidMove(0, 0), "Top-left corner should be valid");
        assertTrue(rules.isValidMove(14, 14), "Bottom-right corner should be valid");
        
        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 7), "Negative row should be invalid");
        assertFalse(rules.isValidMove(7, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(15, 7), "Row beyond board should be invalid");
        assertFalse(rules.isValidMove(7, 15), "Column beyond board should be invalid");
        
        // Test invalid moves on occupied positions
        // First, make a move to occupy a position
        assertTrue(rules.recordMove(7, 7, 1), "First move should be successful");
        assertFalse(rules.isValidMove(7, 7), "Occupied position should be invalid");
    }
}