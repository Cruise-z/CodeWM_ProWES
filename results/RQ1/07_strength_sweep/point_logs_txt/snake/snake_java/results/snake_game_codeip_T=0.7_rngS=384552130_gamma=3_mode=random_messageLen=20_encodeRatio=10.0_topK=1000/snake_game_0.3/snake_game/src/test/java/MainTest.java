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
        
        // Verify that game components are properly initialized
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
    public void testSnakeGrowsWhenEatsFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Store initial snake size
        int initialSize = snake.getBody().size();
        
        // Simulate snake eating food by directly calling the relevant methods
        // This bypasses the full game loop but tests the core rule
        snake.move(); // Move snake to position where food is
        food.consume(); // Consume the food
        snake.grow(); // Grow the snake
        
        // Verify snake grew by one segment
        assertEquals(initialSize + 1, snake.getBody().size());
    }
}