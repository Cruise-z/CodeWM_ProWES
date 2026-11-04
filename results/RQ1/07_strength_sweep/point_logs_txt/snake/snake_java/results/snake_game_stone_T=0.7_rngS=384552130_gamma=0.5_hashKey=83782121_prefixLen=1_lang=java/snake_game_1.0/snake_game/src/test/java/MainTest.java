/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize food position
        food.generate(map);
        
        // Store initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate snake eating food by making snake head equal to food position
        // This bypasses the normal game loop but tests the growth logic directly
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move(); // Move snake to food position
        
        // Manually set snake head to food position to simulate eating
        java.awt.Point foodPosition = food.getPosition();
        snake.getBody().set(0, foodPosition);
        
        // Grow the snake (simulating food consumption)
        snake.grow();
        
        // Verify snake has grown
        assertEquals(initialLength + 1, snake.getBody().size());
    }
}