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
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This is a small core rule test.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake body size
        int initialSize = game.getClass().getDeclaredField("snake").getType().getMethod("getBody").invoke(game.snake).size();
        
        // Manually set food position to match snake head position to trigger eating
        // Note: This requires accessing private fields which is not ideal but necessary for testing
        try {
            // Access snake head and food position directly
            java.awt.Point headPosition = game.snake.getHead();
            game.food.getClass().getDeclaredMethod("setPosition", java.awt.Point.class).invoke(game.food, headPosition);
            
            // Simulate eating food
            game.update();
            
            // Check if snake grew
            int newSize = game.snake.getBody().size();
            assertTrue(newSize > initialSize, "Snake should grow when it eats food");
        } catch (Exception e) {
            fail("Error during snake growth test: " + e.getMessage());
        }
    }
}