import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be started and ended.
     */
    @Test
    public void testGameLifecycle() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game can be started and ended without exceptions
        game.startGame();
        game.endGame();
        
        // Since startGame and endGame don't have return values,
        // we're mainly testing that they execute without throwing exceptions
        assertTrue(true); // Placeholder assertion to satisfy JUnit
    }

    /**
     * Test one small core rule: move validation.
     * This test ensures that the game rules correctly validate moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7));
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5));
        assertFalse(rules.isValidMove(15, 5));
        assertFalse(rules.isValidMove(5, -1));
        assertFalse(rules.isValidMove(5, 15));
        
        // Test valid move on edge of board
        assertTrue(rules.isValidMove(0, 0));
        assertTrue(rules.isValidMove(14, 14));
        
        // Test placing a stone and then validating the same position
        rules.placeStone(7, 7, 1);
        assertFalse(rules.isValidMove(7, 7)); // Should be invalid now as it's occupied
    }
}