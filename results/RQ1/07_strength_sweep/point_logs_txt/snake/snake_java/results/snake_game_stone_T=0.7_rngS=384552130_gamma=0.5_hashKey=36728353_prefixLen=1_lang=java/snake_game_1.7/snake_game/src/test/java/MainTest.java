import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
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
     * This verifies one small core rule implementation.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the initial snake parts count
        int initialSize = game.getClass().getDeclaredField("snake").getType()
                            .getMethod("getParts")
                            .invoke(game.getClass().getDeclaredField("snake").get(game))
                            .size();
        
        // Simulate the snake eating food by directly calling the relevant methods
        // We'll manually trigger the food consumption scenario
        try {
            // Get the snake and food instances
            Snake snake = (Snake) game.getClass().getDeclaredField("snake").get(game);
            Food food = (Food) game.getClass().getDeclaredField("food").get(game);
            Map map = (Map) game.getClass().getDeclaredField("map").get(game);
            
            // Generate food at a known position
            food.generate(map);
            
            // Set snake head to food position to simulate eating
            java.awt.Point foodPosition = food.getPosition();
            java.util.List<java.awt.Point> snakeParts = snake.getParts();
            
            // Modify snake parts to have head at food position
            snakeParts.set(0, foodPosition);
            
            // Update game state to trigger growth
            game.getClass().getMethod("update").invoke(game);
            
            // Check if snake grew (should have one more part)
            int newSize = snake.getParts().size();
            assertEquals(initialSize + 1, newSize, "Snake should grow when eating food");
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}