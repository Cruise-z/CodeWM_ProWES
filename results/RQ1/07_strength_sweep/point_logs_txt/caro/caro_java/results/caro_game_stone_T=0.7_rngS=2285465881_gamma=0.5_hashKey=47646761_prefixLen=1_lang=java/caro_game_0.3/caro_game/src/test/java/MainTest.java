/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game);
        
        // Verify that the game can be started and ended
        // This test focuses on the wiring rather than detailed game logic
        assertDoesNotThrow(() -> {
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Test one small core rule: move validation in the Rules class.
     * This ensures that the game rules correctly validate moves.
     */
    @Test
    public void testMoveValidationRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move within board boundaries and empty position
        assertTrue(rules.isValidMove(7, 7), "Valid move at center should be accepted");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 7), "Move outside left boundary should be rejected");
        assertFalse(rules.isValidMove(15, 7), "Move outside right boundary should be rejected");
        assertFalse(rules.isValidMove(7, -1), "Move outside top boundary should be rejected");
        assertFalse(rules.isValidMove(7, 15), "Move outside bottom boundary should be rejected");
        
        // Test invalid move on occupied position
        rules.placeStone(7, 7, 1); // Place a stone at position (7, 7)
        assertFalse(rules.isValidMove(7, 7), "Move on occupied position should be rejected");
    }
}