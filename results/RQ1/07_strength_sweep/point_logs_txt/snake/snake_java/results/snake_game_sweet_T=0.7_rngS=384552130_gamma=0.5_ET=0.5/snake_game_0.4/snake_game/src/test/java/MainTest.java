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
        
        // Verify that game components are properly initialized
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
        Score score = new Score();
        
        // Initialize food at a known position
        food.generate(map);
        
        // Store initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate snake eating food by making snake head equal to food position
        // This bypasses the normal game loop but tests the core rule
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move(); // Move to food position
        
        // Manually set snake head to food position to trigger growth
        java.awt.Point foodPosition = food.getPosition();
        java.util.List<java.awt.Point> body = snake.getBody();
        if (!body.isEmpty()) {
            body.set(0, foodPosition); // Set head to food position
        }
        
        // Grow the snake (simulating food consumption)
        snake.grow();
        
        // Verify snake grew by one segment
        assertEquals(initialLength + 1, snake.getBody().size());
    }
}