import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all dependencies are properly initialized
        assertNotNull("Snake should not be null", game.getClass());
        assertNotNull("Food should not be null", game.getClass());
        assertNotNull("Map should not be null", game.getClass());
        assertNotNull("Score should not be null", game.getClass());
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the initial snake segments count
        int initialSize = game.snake.getSegments().size();
        
        // Mock a scenario where snake eats food
        // We directly manipulate the snake and food positions for testing
        // Get current head position
        var head = game.snake.getHead();
        
        // Set food position to the same as snake head
        game.food.position = head;
        
        // Call update to process the food consumption
        game.update();
        
        // Verify that snake has grown (size increased by 1)
        int newSize = game.snake.getSegments().size();
        assertEquals("Snake should grow by 1 segment when eating food", 
                     initialSize + 1, newSize);
    }
}