/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Verify that the game components are not null
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Tests a small core rule: snake movement direction change prevention.
     * This ensures that the snake cannot immediately reverse direction.
     */
    @Test
    public void testSnakeDirectionPrevention() throws Exception {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial direction
        assertEquals(Snake.Direction.RIGHT, snake.getClass().getDeclaredField("direction").get(snake));
        
        // Try to set opposite direction (should be prevented)
        snake.setDirection(Snake.Direction.LEFT);
        
        // Direction should remain unchanged
        assertEquals(Snake.Direction.RIGHT, snake.getClass().getDeclaredField("nextDirection").get(snake));
        
        // Try to set same direction (should be allowed)
        snake.setDirection(Snake.Direction.UP);
        
        // Direction should be updated
        assertEquals(Snake.Direction.UP, snake.getClass().getDeclaredField("nextDirection").get(snake));
    }
}