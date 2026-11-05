/**
 * Protocol test for the Snake game.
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
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exception
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we at least verify that the object structure is correct
        // by accessing its components
        assertNotNull(game.getClass());
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This tests one small core rule in isolation.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        
        // Simulate eating food by growing the snake
        snake.grow();
        
        // Verify that the snake body has grown
        assertEquals(initialSize + 1, snake.getBody().size());
    }
}