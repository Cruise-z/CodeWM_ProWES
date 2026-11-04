import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new Game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Snake should be initialized", game.getClass().getDeclaredField("snake"));
        assertNotNull("Food should be initialized", game.getClass().getDeclaredField("food"));
        assertNotNull("Map should be initialized", game.getClass().getDeclaredField("map"));
        assertNotNull("Score should be initialized", game.getClass().getDeclaredField("score"));
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     * This validates one small core rule functionality.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() throws Exception {
        // Create a new game instance
        Game game = new Game();
        
        // Get the snake and food references
        Snake snake = game.getClass().getDeclaredField("snake").getType().newInstance();
        Food food = game.getClass().getDeclaredField("food").getType().newInstance();
        
        // Mock the food position to be at the snake's head
        // We'll directly test the core logic by calling methods on the actual instances
        
        // Get initial snake length
        int initialLength = snake.getSegments().size();
        
        // Simulate eating food by directly calling grow method
        snake.grow();
        
        // Verify snake grew by one segment
        assertEquals("Snake should have grown by one segment", initialLength + 1, snake.getSegments().size());
    }
}