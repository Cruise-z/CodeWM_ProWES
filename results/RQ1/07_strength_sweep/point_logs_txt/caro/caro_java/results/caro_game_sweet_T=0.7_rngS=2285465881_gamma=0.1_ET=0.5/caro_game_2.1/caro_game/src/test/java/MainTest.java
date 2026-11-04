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
        // Test that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame() without a full game loop,
            // but we can verify the object creation works
        });
    }

    /**
     * Tests one small core rule: move validation.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testMoveValidation() {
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
        
        // Test that a move becomes invalid after being made
        Player player1 = new Player("Player 1");
        rules.makeMove(player1, 0, 0);
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being made");
    }
}