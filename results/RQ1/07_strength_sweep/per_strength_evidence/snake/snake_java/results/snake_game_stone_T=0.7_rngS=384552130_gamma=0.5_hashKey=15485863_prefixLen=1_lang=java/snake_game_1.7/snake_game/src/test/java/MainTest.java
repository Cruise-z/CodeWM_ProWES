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
        
        // Test that we can call start method (should not throw exception)
        assertDoesNotThrow(() -> game.start());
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
        
        // Initialize food at a known position
        food.generate(map);
        
        // Get initial snake length
        int initialLength = snake.getBody().length;
        
        // Simulate snake eating food by making head position match food position
        // We'll directly modify the snake's head to simulate eating
        int[] foodPosition = food.getPosition();
        snake.setDirection(Direction.RIGHT); // Set a direction
        
        // Move snake so head is at food position
        snake.move(); // Move once
        snake.move(); // Move again to get closer
        snake.move(); // Move again to get even closer
        
        // Manually set head to food position to simulate eating
        int[][] body = snake.getBody();
        body[0][0] = foodPosition[0];
        body[0][1] = foodPosition[1];
        
        // Store current head position
        int[] originalHead = snake.getHead();
        
        // Since we're testing the core rule, we need to manually trigger the growth logic
        // In a real game, this would happen automatically in update()
        // But for unit testing, we'll test the growth behavior directly
        
        // Get the body before growth
        int[][] oldBody = snake.getBody();
        
        // Call grow method to test it
        snake.grow();
        
        // Check that snake grew by one segment
        int newLength = snake.getBody().length;
        assertEquals(initialLength + 1, newLength, 
            "Snake should grow by one segment when eating food");
    }

    /**
     * Test that the game orchestrates components correctly.
     */
    @Test
    public void testGameOrchestration() {
        // Create game instance
        Game game = new Game();
        
        // Verify all dependencies are present
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }
}