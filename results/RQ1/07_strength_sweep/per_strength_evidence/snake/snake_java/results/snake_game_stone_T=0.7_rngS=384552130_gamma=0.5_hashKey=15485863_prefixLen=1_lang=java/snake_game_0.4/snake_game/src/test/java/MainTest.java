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
        // Create a new game instance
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
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake body size
        int initialSize = game.getClass().getDeclaredField("snake").getType()
                .getMethod("getBody")
                .invoke(game.getClass().getDeclaredField("snake").get(game))
                .size();
        
        // Manually set food position to match snake head to simulate eating
        try {
            // Get snake head
            Object snake = game.getClass().getDeclaredField("snake").get(game);
            Object head = snake.getClass().getMethod("getHead").invoke(snake);
            
            // Set food position to snake head
            Object food = game.getClass().getDeclaredField("food").get(game);
            food.getClass().getMethod("setPosition", java.awt.Point.class)
                    .invoke(food, head);
            
            // Simulate the update cycle
            game.getClass().getMethod("update").invoke(game);
            
            // Check if snake grew
            int newSize = snake.getClass().getMethod("getBody").invoke(snake).size();
            assertTrue(newSize > initialSize, "Snake should grow when eating food");
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}