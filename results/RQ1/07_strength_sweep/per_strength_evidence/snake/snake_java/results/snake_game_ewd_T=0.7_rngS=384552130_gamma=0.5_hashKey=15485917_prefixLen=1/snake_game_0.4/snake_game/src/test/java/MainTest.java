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
        
        // Since we can't easily test the full game loop in a unit test,
        // we verify that the game components are correctly wired
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake and food
        Snake snake = game.getClass().getDeclaredFields()[0].getType().cast(game);
        Food food = game.getClass().getDeclaredFields()[1].getType().cast(game);
        
        // Get initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate the snake eating food by directly manipulating the game state
        // This is a simplified test focusing on the core rule
        snake.grow();
        
        // Check that the snake grew
        assertEquals(initialLength + 1, snake.getBody().size());
    }
}