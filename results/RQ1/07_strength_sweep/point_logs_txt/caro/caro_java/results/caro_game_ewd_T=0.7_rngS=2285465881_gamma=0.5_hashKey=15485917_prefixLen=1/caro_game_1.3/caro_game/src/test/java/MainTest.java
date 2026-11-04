/**
 * Protocol-level test for the Caro game.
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
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame() without side effects,
            // but we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: valid move validation.
     * This test ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid moves within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(7, 7), "Move at (7,7) should be valid");
        assertTrue(rules.isValidMove(14, 14), "Move at (14,14) should be valid");
        
        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Test invalid move on occupied cell
        rules.placeStone(0, 0, 1); // Place a stone at (0,0)
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid when occupied");
    }
}