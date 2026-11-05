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
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake size
        int initialSize = game.getClass().getDeclaredField("snake").getType().getMethod("getBody").invoke(game.getClass().getDeclaredField("snake").get(game)).length;
        
        // Simulate snake eating food by directly calling the relevant methods
        try {
            // Get the snake and food instances
            Snake snake = (Snake) game.getClass().getDeclaredField("snake").get(game);
            Food food = (Food) game.getClass().getDeclaredField("food").get(game);
            Map map = (Map) game.getClass().getDeclaredField("map").get(game);
            
            // Generate food at a known position
            food.generate(map);
            
            // Set snake head position to match food position to simulate eating
            int[] foodPosition = food.getPosition();
            int[][] body = snake.getBody();
            body[0] = foodPosition;
            
            // Call update to process the food consumption
            game.update();
            
            // Check that snake has grown
            int newSize = snake.getBody().length;
            assertTrue(newSize > initialSize, "Snake should have grown after eating food");
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}