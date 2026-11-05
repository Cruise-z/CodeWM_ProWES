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
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        
        // Verify that the game can be started (no exceptions thrown)
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Reset the game to initial state
        game.resetGame();
        
        // Get initial snake body size
        int initialSize = game.snake.getBody().size();
        
        // Manually set food position to match snake head position to simulate eating
        // Note: We're directly accessing the food position here for testing purposes
        // In a real scenario, this would happen during normal gameplay
        game.food.generate(game.map);
        
        // Simulate the snake eating food by manually setting the food position
        // to match the snake's head position
        game.food.position = game.snake.getHead();
        
        // Call update to process the food consumption
        game.update();
        
        // After eating, the snake should have grown by one segment
        int newSize = game.snake.getBody().size();
        
        // Verify that the snake grew correctly
        assertEquals(initialSize + 1, newSize, 
            "Snake should grow by one segment when it eats food");
    }
}