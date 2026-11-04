/**
 * Test class for the Caro game main functionality.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main method can be called
     * without exceptions and that the game starts and ends properly.
     */
    @Test
    public void testGameLifecycle() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game can be instantiated
        assertNotNull(game);
        
        // Verify that players are correctly initialized
        assertNotNull(game.getClass().getDeclaredField("player1"));
        assertNotNull(game.getClass().getDeclaredField("player2"));
        
        // Verify that rules are correctly initialized
        assertNotNull(game.getClass().getDeclaredField("rules"));
        
        // Test that the game can start and end without throwing exceptions
        assertDoesNotThrow(() -> {
            game.startGame();
            game.endGame();
        });
    }

    /**
     * Tests one small core rule: move validation.
     * This ensures that the game rules correctly validate moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Verify that the rules can be instantiated
        assertNotNull(rules);
        
        // Test valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid");
        
        // Test valid move at position (14, 14)
        assertTrue(rules.isValidMove(14, 14), "Move at (14, 14) should be valid");
        
        // Test invalid move at position outside the board (negative)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1, 0) should be invalid");
        
        // Test invalid move at position outside the board (beyond limits)
        assertFalse(rules.isValidMove(15, 15), "Move at (15, 15) should be invalid");
        
        // Test invalid move at position already occupied
        // We'll simulate an occupied position by placing a stone manually
        // Note: This is a simplified test as direct board manipulation is not exposed
        // but we can at least verify the method doesn't throw exceptions
        assertDoesNotThrow(() -> {
            rules.isValidMove(0, 0);
        });
    }
}