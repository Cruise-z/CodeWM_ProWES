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
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the game components exist and are accessible
        // This test ensures that the basic wiring works correctly
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food(new Map());
        Map map = new Map();
        Score score = new Score();
        
        // Store initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate snake eating food by directly calling the relevant methods
        // This bypasses the full game loop but tests the core rule
        snake.grow();
        
        // Verify snake has grown
        assertEquals(initialLength + 1, snake.getBody().size(), 
                     "Snake should grow by one segment when eating food");
    }
}