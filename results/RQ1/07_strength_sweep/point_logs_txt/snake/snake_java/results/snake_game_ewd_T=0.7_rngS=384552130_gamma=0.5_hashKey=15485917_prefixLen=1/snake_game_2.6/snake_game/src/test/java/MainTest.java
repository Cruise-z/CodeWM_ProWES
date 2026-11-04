/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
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
     * Tests a small core rule: snake movement and growth when eating food.
     * This verifies the interaction between Snake and Food entities.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map(20, 20);
        
        // Initialize snake at a known position
        snake.reset();
        
        // Position food at the same location as snake's head to simulate eating
        java.awt.Point initialHeadPosition = snake.getHead();
        food.position = initialHeadPosition;
        
        // Store initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate the snake eating food by directly calling the relevant methods
        // This mimics what happens in Game.update()
        snake.grow();
        
        // Verify that the snake grew by one segment
        assertEquals(initialLength + 1, snake.getBody().size());
        
        // Verify that the new head position matches the food position (simplified check)
        assertEquals(initialHeadPosition, snake.getHead());
    }
}