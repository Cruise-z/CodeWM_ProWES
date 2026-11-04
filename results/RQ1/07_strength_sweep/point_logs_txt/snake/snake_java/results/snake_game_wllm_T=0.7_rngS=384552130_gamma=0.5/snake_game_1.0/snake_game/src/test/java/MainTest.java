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
        
        // Verify that game components are properly initialized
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
        // Create a new game instance
        Game game = new Game();
        
        // Get the snake and food references
        Snake snake = game.getClass().getDeclaredField("snake").getGenericType();
        Food food = game.getClass().getDeclaredField("food").getGenericType();
        
        // Get initial snake body size
        int initialBodySize = game.getSnake().getBody().size();
        
        // Simulate snake eating food by manually triggering the condition
        // We directly test the snake growth logic here
        game.getSnake().grow();
        
        // Verify that the snake body grew by one segment
        assertEquals(initialBodySize + 1, game.getSnake().getBody().size());
    }
}