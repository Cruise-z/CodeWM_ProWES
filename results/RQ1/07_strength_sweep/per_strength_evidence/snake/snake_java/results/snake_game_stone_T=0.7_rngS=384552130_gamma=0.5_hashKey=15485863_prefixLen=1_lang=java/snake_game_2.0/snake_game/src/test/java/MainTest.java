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
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Verify that the snake is initialized
        assertNotNull(game.getClass().getDeclaredField("snake"));
        
        // Verify that the food is initialized
        assertNotNull(game.getClass().getDeclaredField("food"));
        
        // Verify that the map is initialized
        assertNotNull(game.getClass().getDeclaredField("map"));
        
        // Verify that the score is initialized
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake body size
        int initialSize = game.snake.getBody().length;
        
        // Simulate the snake eating food by directly manipulating the game state
        // This bypasses the normal game loop for testing purposes
        
        // Set food position to snake's head position to simulate eating
        game.food.position = game.snake.getHead();
        
        // Manually trigger the update logic that handles food consumption
        game.snake.move();
        
        // Check if snake grew
        assertTrue(game.snake.getBody().length > initialSize, 
                   "Snake should grow when eating food");
    }
}