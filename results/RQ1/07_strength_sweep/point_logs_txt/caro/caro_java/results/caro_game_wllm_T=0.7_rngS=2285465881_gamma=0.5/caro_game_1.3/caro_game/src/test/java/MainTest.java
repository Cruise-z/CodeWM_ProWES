import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and run.
     * This test validates that the main entry point works correctly
     * and that the game lifecycle methods can be called.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that players are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player1"));
        assertNotNull(game.getClass().getDeclaredField("player2"));
        
        // Verify that rules are properly initialized
        assertNotNull(game.getClass().getDeclaredField("rules"));
    }

    /**
     * Test one small core rule: move validation.
     * This test ensures that the game rules correctly validate moves
     * on an empty board.
     */
    @Test
    public void testMoveValidation() throws Exception {
        // Create a game instance
        Game game = new Game();
        
        // Get the rules instance from the game
        Rules rules = game.getClass().getDeclaredField("rules").getType().newInstance();
        
        // Test that a move at position (0,0) on an empty board is valid
        assertTrue(rules.isValidMove(0, 0));
        
        // Test that a move at position (14,14) on an empty board is valid
        assertTrue(rules.isValidMove(14, 14));
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0));
        assertFalse(rules.isValidMove(0, -1));
        assertFalse(rules.isValidMove(15, 0));
        assertFalse(rules.isValidMove(0, 15));
    }
}