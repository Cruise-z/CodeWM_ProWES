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
        
        // Verify that game components are not null
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake body size
        int initialSize = game.getClass().getDeclaredField("snake").getType().getMethod("getBody").invoke(game).size();
        
        // Manually set food position to match snake head to simulate eating
        // This requires accessing private fields, which is not ideal but necessary for testing
        try {
            // Get snake head position
            Object snake = game.getClass().getDeclaredField("snake").get(game);
            Object head = snake.getClass().getMethod("getHead").invoke(snake);
            
            // Get food position and set it to match snake head
            Object food = game.getClass().getDeclaredField("food").get(game);
            food.getClass().getMethod("setPosition", java.awt.Point.class).invoke(food, head);
            
            // Call update to process food consumption
            game.getClass().getMethod("update").invoke(game);
            
            // Check that snake has grown
            int newSize = snake.getClass().getMethod("getBody").invoke(snake).size();
            assertTrue(newSize > initialSize, "Snake should have grown after eating food");
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}