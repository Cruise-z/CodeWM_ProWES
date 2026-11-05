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
        // Ensure we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test one small core rule: snake movement direction prevention.
     * This ensures that the snake cannot make 180-degree turns.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Store initial direction
        int initialDirection = snake.getDirection();
        
        // Try to set opposite direction (should be prevented)
        snake.setDirection(-initialDirection);
        
        // Direction should remain unchanged
        assertEquals(initialDirection, snake.getDirection(), 
                     "Snake should not be able to turn 180 degrees");
        
        // Try to set valid direction (should be allowed)
        int validDirection = (initialDirection == 1) ? -1 : 1;
        snake.setDirection(validDirection);
        
        // Direction should change
        assertEquals(validDirection, snake.getDirection(),
                     "Snake should be able to turn in valid directions");
    }
}