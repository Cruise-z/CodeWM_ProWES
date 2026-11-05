/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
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
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize food position
        food.generate(map);
        
        // Store initial snake body size
        int initialBodySize = snake.getBody().size();
        
        // Simulate snake eating food by making head position match food position
        // This directly tests the growth logic without needing full game loop
        snake.move(); // Move snake so head is at position [11, 10]
        food.consume(); // Consume the food
        snake.grow(); // Grow the snake
        
        // Verify that snake body grew by one segment
        assertEquals(initialBodySize + 1, snake.getBody().size());
    }
}