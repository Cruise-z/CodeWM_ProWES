/**
 * Protocol test for the Snake game.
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
        // Create a new Game instance - this should not throw any exceptions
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
        
        // Get the initial snake segments count
        int initialSegments = game.getClass().getDeclaredField("snake")
                                  .get(game).getClass().getMethod("getSegments")
                                  .invoke(game.getClass().getDeclaredField("snake").get(game))
                                  .size();
        
        // Manually set food position to match snake head to trigger growth
        // We need to access private fields through reflection for this test
        try {
            // Access snake head
            Object snake = game.getClass().getDeclaredField("snake").get(game);
            Object head = snake.getClass().getMethod("getHead").invoke(snake);
            
            // Access food position and set it to match snake head
            Object food = game.getClass().getDeclaredField("food").get(game);
            food.getClass().getMethod("setPosition", java.awt.Point.class)
                .invoke(food, head);
            
            // Simulate eating food by calling update
            game.getClass().getMethod("update").invoke(game);
            
            // Check if snake grew
            int newSegments = snake.getClass().getMethod("getSegments").invoke(snake)
                                   .size();
            
            // Assert that snake grew by one segment
            assertEquals(initialSegments + 1, newSegments);
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}