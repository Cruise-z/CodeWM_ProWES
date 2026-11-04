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
        assertNotNull(game, "Game should be instantiated successfully");
        
        // Verify that components are not null
        assertNotNull(game.snake, "Snake component should be initialized");
        assertNotNull(game.food, "Food component should be initialized");
        assertNotNull(game.map, "Map component should be initialized");
        assertNotNull(game.score, "Score component should be initialized");
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake length
        int initialLength = game.snake.getBodyLength();
        
        // Simulate the snake eating food by directly manipulating
        // the food position to match the snake's head position
        game.food.position = game.snake.getHead();
        
        // Update the game state (which should trigger food consumption)
        game.update();
        
        // Verify that the snake has grown
        assertTrue(game.snake.getBodyLength() > initialLength, 
                   "Snake should grow when eating food");
    }
}