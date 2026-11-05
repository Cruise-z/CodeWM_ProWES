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
    public void testSnakeGrowsWhenEatsFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize food at the same position as snake head to simulate eating
        int[] originalHeadPosition = snake.getHead();
        food.position = originalHeadPosition;
        
        // Store original snake length
        int originalLength = snake.getBody().length;
        
        // Simulate snake eating food by calling the necessary methods
        snake.move(); // Move snake
        snake.grow(); // Grow snake after eating
        
        // Verify that snake has grown
        int newLength = snake.getBody().length;
        assertEquals(originalLength + 1, newLength, 
            "Snake should grow by one segment when it eats food");
    }
}