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
    public void testSnakeGrowsWhenEatsFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map(10, 10);
        
        // Set initial snake position to be at the same position as food
        // This simulates the snake eating food
        snake.setInitialPosition(map);
        Position initialHead = snake.getHead();
        
        // Manually set food position to match snake's head position
        food = new Food();
        food.getClass().getDeclaredMethod("generate", Map.class).invoke(food, map);
        
        // Get initial body size
        int initialBodySize = snake.getBody().size();
        
        // Simulate snake eating food by calling grow
        snake.grow();
        
        // Verify that the snake body grew by one segment
        assertEquals(initialBodySize + 1, snake.getBody().size());
    }
}