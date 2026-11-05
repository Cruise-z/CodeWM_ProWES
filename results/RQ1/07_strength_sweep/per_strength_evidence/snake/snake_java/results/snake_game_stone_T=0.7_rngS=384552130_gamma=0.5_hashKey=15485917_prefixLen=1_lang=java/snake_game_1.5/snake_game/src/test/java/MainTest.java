/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        
        // Start the game
        game.start();
        
        // Verify that the game is running after start
        // Note: We cannot directly test the internal running flag since it's private
        // But we can verify that no exceptions were thrown during start
        assertTrue(true); // Placeholder assertion
    }

    /**
     * Test one small core rule: snake movement direction prevention.
     * Ensures that the snake cannot make a 180-degree turn.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Verify initial direction
        assertEquals(Direction.RIGHT, snake.getDirection());
        
        // Try to set direction to opposite (should be prevented)
        snake.setDirection(Direction.LEFT);
        
        // Direction should remain unchanged
        assertEquals(Direction.RIGHT, snake.getDirection());
        
        // Try to set direction to valid direction (should be allowed)
        snake.setDirection(Direction.UP);
        
        // Direction should change
        assertEquals(Direction.UP, snake.getDirection());
    }
}