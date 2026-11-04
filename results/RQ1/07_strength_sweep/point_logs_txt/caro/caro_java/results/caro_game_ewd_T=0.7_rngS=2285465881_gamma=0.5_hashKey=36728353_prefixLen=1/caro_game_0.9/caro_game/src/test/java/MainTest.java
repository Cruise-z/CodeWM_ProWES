/**
 * Test class for the Caro game main entry point.
 * This test verifies basic runtime wiring and one small core rule.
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
        // Test that Main can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Test that game can be started and ended
        // Note: This test doesn't actually execute the game logic,
        // but verifies the method calls don't throw exceptions
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: move validation.
     * Verifies that the game rules correctly validate moves on the board.
     */
    @Test
    public void testMoveValidationRule() {
        // Create a game instance to access rules
        Game game = new Game();
        
        // Get the rules instance
        Rules rules = game.rules;
        
        // Test valid move within board boundaries and empty position
        assertTrue(rules.isValidMove(7, 7), "Valid move at center should be accepted");
        
        // Test invalid move - out of board boundaries
        assertFalse(rules.isValidMove(-1, 7), "Move outside board should be rejected");
        assertFalse(rules.isValidMove(15, 7), "Move outside board should be rejected");
        assertFalse(rules.isValidMove(7, -1), "Move outside board should be rejected");
        assertFalse(rules.isValidMove(7, 15), "Move outside board should be rejected");
        
        // Test invalid move - occupied position
        rules.placeStone(7, 7, 1); // Place a stone at position (7,7)
        assertFalse(rules.isValidMove(7, 7), "Move on occupied position should be rejected");
    }
}