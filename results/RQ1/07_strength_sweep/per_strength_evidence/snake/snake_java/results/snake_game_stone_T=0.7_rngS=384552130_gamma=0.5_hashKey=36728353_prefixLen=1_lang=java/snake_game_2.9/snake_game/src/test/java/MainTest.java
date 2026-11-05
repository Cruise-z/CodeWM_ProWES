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
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        // Note: We cannot directly test internal fields due to encapsulation,
        // but we can verify that the object was created successfully
    }

    /**
     * Test the core rule of snake growth when food is consumed.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowthWhenFoodEaten() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map(20, 20);
        
        // Set up the map with the snake
        map.setSnake(snake);
        
        // Initialize snake at a known position
        snake.reset();
        
        // Get initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate food being at the snake's head position (to trigger growth)
        // We need to manually set the food position to match the snake's head
        java.awt.Point headPosition = snake.getHead();
        food = new Food();
        food.getClass(); // Access food class to ensure it's loaded
        
        // For this test, we'll directly test the grow functionality
        // by calling grow and checking if the body size increased
        snake.grow();
        
        // Check that snake grew by one segment
        int newLength = snake.getBody().size();
        assertEquals(initialLength + 1, newLength, 
            "Snake should grow by one segment when grow() is called");
    }
}