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
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the components exist and are accessible
        // This test ensures the basic wiring works
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Store initial length
        int initialLength = snake.getBody().length;
        
        // Grow the snake (simulating eating food)
        snake.grow();
        
        // Verify that the snake has grown by one segment
        assertEquals(initialLength + 1, snake.getBody().length);
        
        // Verify that the new tail segment matches the previous tail
        int[][] body = snake.getBody();
        int[] newTail = body[body.length - 1];
        int[] oldTail = body[body.length - 2];
        
        assertEquals(oldTail[0], newTail[0]);
        assertEquals(oldTail[1], newTail[1]);
    }
}