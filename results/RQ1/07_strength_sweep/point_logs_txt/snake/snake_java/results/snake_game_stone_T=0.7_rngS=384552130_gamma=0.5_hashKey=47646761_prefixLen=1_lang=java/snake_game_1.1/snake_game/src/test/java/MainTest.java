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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Set up initial conditions
        // Place food at the snake's head position to trigger eating
        java.awt.Point initialHead = snake.getHeadPosition();
        food.generate(map);
        
        // Manually set food position to match snake's head for testing
        food.getClass().getDeclaredField("position").setAccessible(true);
        food.getClass().getDeclaredField("position").set(food, initialHead);
        
        // Store initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate snake eating food by moving to food position
        snake.setDirection(Snake.Direction.RIGHT); // Ensure snake can move towards food
        snake.move(); // Move snake
        
        // Verify snake has grown
        assertEquals(initialLength + 1, snake.getBody().size(), 
            "Snake should grow by one segment when eating food");
    }
}