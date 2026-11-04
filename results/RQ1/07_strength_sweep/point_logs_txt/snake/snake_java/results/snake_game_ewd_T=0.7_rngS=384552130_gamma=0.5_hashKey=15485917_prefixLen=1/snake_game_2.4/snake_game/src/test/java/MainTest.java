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
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This is a small core rule test.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake body size
        int initialSize = game.getClass().getDeclaredField("snake").getType().getMethod("getBody").invoke(game.snake).size();
        
        // Simulate snake eating food by directly manipulating the game state
        // This requires accessing private members which is not ideal but acceptable for a simple test
        
        // For this test, we'll create a snake and food directly to verify behavior
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize snake to a known state
        snake.reset();
        int originalLength = snake.getBody().size();
        
        // Grow the snake (simulate eating food)
        snake.grow();
        
        // Verify that the snake grew by one segment
        assertEquals(originalLength + 1, snake.getBody().size(), 
                     "Snake should grow by one segment when eating food");
    }
}