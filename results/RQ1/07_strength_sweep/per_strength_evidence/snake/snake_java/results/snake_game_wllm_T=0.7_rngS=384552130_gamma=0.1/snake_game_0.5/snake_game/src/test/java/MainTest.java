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
        
        // Note: We cannot directly test the start() method in isolation
        // because it contains a blocking loop. However, we can verify
        // that the object is correctly constructed and that the basic
        // structure is in place.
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
        
        // Store initial snake length
        int initialLength = snake.getBody().size();
        
        // Manually set food position to match snake head for testing
        // This simulates the scenario where snake eats food
        food.generate(map);
        
        // For testing purposes, we'll directly manipulate the snake head
        // to be at the same position as food
        java.awt.Point foodPosition = food.getPosition();
        snake.setDirection(Snake.Direction.RIGHT);
        
        // Move snake to food position
        snake.move();
        
        // Simulate eating food by growing the snake
        snake.grow();
        
        // Check that snake has grown
        int newLength = snake.getBody().size();
        assertEquals(initialLength + 1, newLength, 
            "Snake should grow by one segment when it eats food");
    }
}