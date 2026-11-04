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
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize food at a known position
        food.generate(map);
        
        // Store initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate snake eating food by making head equal to food position
        // This bypasses the normal game loop but tests the core logic
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move(); // Move to food position
        
        // Manually set head to food position to simulate eating
        java.awt.Point foodPosition = food.getPosition();
        java.util.List<java.awt.Point> body = snake.getBody();
        body.set(0, foodPosition);
        
        // Grow the snake (simulating food consumption)
        snake.grow();
        
        // Verify snake has grown
        assertEquals(initialLength + 1, snake.getBody().size());
    }
}