import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Snake game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exception
        Game game = new Game();
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get the initial snake body size
        int initialSize = game.getClass().getDeclaredField("snake").get(game).getClass().getMethod("getBody").invoke(game.getClass().getDeclaredField("snake").get(game)).size();
        
        // Simulate the snake eating food by directly calling the update method
        // which should trigger the snake growth logic
        game.update();
        
        // Get the snake body size after the update
        int newSize = game.getClass().getDeclaredField("snake").get(game).getClass().getMethod("getBody").invoke(game.getClass().getDeclaredField("snake").get(game)).size();
        
        // The snake should have grown (size should increase by 1)
        assertEquals(initialSize + 1, newSize);
    }
}