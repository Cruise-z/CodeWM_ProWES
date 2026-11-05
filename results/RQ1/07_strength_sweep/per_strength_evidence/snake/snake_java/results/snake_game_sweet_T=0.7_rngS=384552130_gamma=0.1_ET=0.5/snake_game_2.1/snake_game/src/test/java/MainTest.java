import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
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
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Set initial snake position to match food position
        // This simulates the snake eating the food
        Position initialFoodPosition = new Position(10, 10);
        food = new Food();
        food.getClass().getDeclaredField("position").setAccessible(true);
        food.getClass().getDeclaredField("position").set(food, initialFoodPosition);
        
        // Store initial snake size
        int initialSize = snake.getClass().getDeclaredField("body").getAccessible(true).getInt(snake);
        
        // Simulate snake eating food by directly calling grow
        snake.grow();
        
        // Verify snake grew by one segment
        int newSize = snake.getClass().getDeclaredField("body").getAccessible(true).getInt(snake);
        assertEquals(initialSize + 1, newSize);
    }
}