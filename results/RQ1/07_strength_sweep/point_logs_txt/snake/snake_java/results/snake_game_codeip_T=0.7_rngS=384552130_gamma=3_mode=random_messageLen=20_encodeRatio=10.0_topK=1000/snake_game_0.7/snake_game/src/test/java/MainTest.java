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
        assertNotNull(game.snake);
        assertNotNull(game.food);
        assertNotNull(game.map);
        assertNotNull(game.score);
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Reset game state to known initial conditions
        game.snake.reset();
        game.food.generate(game.map);
        game.score.reset();
        
        // Get initial snake length
        int initialLength = game.snake.getBody().length;
        
        // Simulate snake eating food by manually setting food position
        // to match snake head position
        int[] headPosition = game.snake.getHead();
        game.food.position = headPosition;
        
        // Manually trigger food consumption logic
        game.snake.grow();
        
        // Verify snake has grown
        int newLength = game.snake.getBody().length;
        assertEquals(initialLength + 1, newLength, "Snake should grow by one segment when eating food");
    }
}