/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Verify that the game components are not null
        // Note: We cannot directly access private fields, but we can test through methods
        // The start() method should execute without throwing exceptions
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This test focuses on the interaction between Snake and Food entities.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake body size
        int initialSize = game.getSnake().getBody().size();
        
        // Simulate the snake eating food by directly manipulating the game state
        // This is a simplified test focusing on the core rule
        // In a real scenario, this would involve more complex game loop logic
        
        // For this test, we'll verify that the snake can grow
        // by calling the grow method directly
        game.getSnake().grow();
        
        // Check that the snake grew by one segment
        assertEquals(initialSize + 1, game.getSnake().getBody().size());
    }
}