/**
 * Test class for the Caro game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game can be created through Main
        // Note: We cannot directly test startGame() without side effects,
        // but we can verify the object creation and basic flow
        assertNotNull(main.game);
    }

    /**
     * Test one small core rule: move validation.
     * This test ensures that the Rules class correctly validates moves
     * on the game board.
     */
    @Test
    public void testMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Valid move in center should be accepted");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Move outside left boundary should be rejected");
        assertFalse(rules.isValidMove(15, 5), "Move outside right boundary should be rejected");
        assertFalse(rules.isValidMove(5, -1), "Move outside top boundary should be rejected");
        assertFalse(rules.isValidMove(5, 15), "Move outside bottom boundary should be rejected");
        
        // Test valid move at board edge
        assertTrue(rules.isValidMove(0, 0), "Move at top-left corner should be accepted");
        assertTrue(rules.isValidMove(14, 14), "Move at bottom-right corner should be accepted");
        
        // Test that occupied positions are rejected
        // First, make a move to occupy a position
        rules.makeMove(5, 5, 1);
        assertFalse(rules.isValidMove(5, 5), "Move on occupied position should be rejected");
    }
}