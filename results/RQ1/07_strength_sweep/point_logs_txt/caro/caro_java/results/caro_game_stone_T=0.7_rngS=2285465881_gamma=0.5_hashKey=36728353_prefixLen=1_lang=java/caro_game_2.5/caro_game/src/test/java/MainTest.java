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
    public void testRuntimeWiring() {
        // Verify that the Main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that the Game instance is properly initialized
        // Note: We cannot directly access the private field, but we can verify
        // that the startGame method runs without throwing an exception
        assertDoesNotThrow(() -> {
            // We create a new Game instance to avoid potential side effects
            Game game = new Game();
            game.startGame();
        });
    }

    /**
     * Tests one small core rule: valid move validation.
     * Ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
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
        
        // Test invalid moves on occupied positions
        // First, place a stone at (5,5)
        rules.placeStone(5, 5, 1);
        assertFalse(rules.isValidMove(5, 5), "Move at (5,5) should be invalid after placing a stone");
    }
}