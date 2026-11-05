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
        
        // Get initial snake segments count
        int initialSize = game.getClass().getDeclaredField("snake").getType().getMethod("getSegments").invoke(game.getClass().getDeclaredField("snake").get(game)).size();
        
        // Manually set food position to match snake head to trigger collision
        try {
            // Access snake head
            Object snake = game.getClass().getDeclaredField("snake").get(game);
            Object head = snake.getClass().getMethod("getHead").invoke(snake);
            
            // Access food and set its position to match snake head
            Object food = game.getClass().getDeclaredField("food").get(game);
            food.getClass().getMethod("setPosition", java.awt.Point.class).invoke(food, head);
            
            // Update game state to trigger food consumption
            game.getClass().getMethod("update").invoke(game);
            
            // Check that snake has grown
            int newSize = snake.getClass().getMethod("getSegments").invoke(snake).size();
            assertTrue(newSize > initialSize, "Snake should have grown after eating food");
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}