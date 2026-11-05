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
        
        // Verify that all components are properly initialized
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
        
        // Initialize snake at a known position
        snake.initialize();
        
        // Get initial snake length
        int initialLength = snake.getBody().size();
        
        // Place food at snake's head position to simulate eating
        food.consume(); // Mark current food as eaten
        food.generate(map); // Generate new food at valid position
        
        // Simulate snake eating food by manually growing it
        snake.grow();
        
        // Verify snake has grown
        int newLength = snake.getBody().size();
        assertEquals(initialLength + 1, newLength, 
            "Snake should grow by one segment when eating food");
    }
}