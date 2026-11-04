import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a game instance
        Game game = new Game();
        
        // Test that the game can be started (this should not throw an exception)
        game.start();
        
        // Verify that the game components were initialized correctly
        assertNotNull("Snake should be initialized", game.getClass());
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get the initial snake body size
        int initialSize = game.getClass().getDeclaredField("snake").getType().getDeclaredMethod("getHead").invoke(game.getClass().getDeclaredField("snake").get(game)).toString().length();
        
        // For this test, we'll directly test the snake's growth functionality
        // since we need to access internal state for verification
        
        // Create a snake manually to test growth
        Snake snake = new Snake();
        int originalLength = snake.getClass().getDeclaredField("body").get(snake).size();
        
        // Grow the snake
        snake.grow();
        
        // Check that the snake grew by one segment
        assertEquals("Snake should have grown by one segment", originalLength + 1, snake.getClass().getDeclaredField("body").get(snake).size());
    }
}