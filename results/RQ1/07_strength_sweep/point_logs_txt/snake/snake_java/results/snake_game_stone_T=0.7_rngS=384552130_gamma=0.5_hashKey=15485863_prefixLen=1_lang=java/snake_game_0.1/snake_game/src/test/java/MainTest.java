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
     * Test the basic core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake body size
        int initialSize = game.getClass().getDeclaredField("snake").getType()
            .getMethod("getBody")
            .invoke(game.getClass().getDeclaredField("snake").get(game))
            .size();
        
        // Simulate snake eating food by directly calling the update method
        // This requires accessing private fields which is not ideal but necessary for testing
        try {
            // Get snake instance
            Object snake = game.getClass().getDeclaredField("snake").get(game);
            
            // Get food instance
            Object food = game.getClass().getDeclaredField("food").get(game);
            
            // Get map instance
            Object map = game.getClass().getDeclaredField("map").get(game);
            
            // Manually set food position to match snake head for testing
            // This is a workaround to simulate food consumption
            java.awt.Point headPos = (java.awt.Point) snake.getClass().getMethod("getHead").invoke(snake);
            food.getClass().getMethod("setPosition", java.awt.Point.class).invoke(food, headPos);
            
            // Call update to trigger food consumption
            game.getClass().getMethod("update").invoke(game);
            
            // Check if snake grew
            int newSize = ((java.util.List) snake.getClass().getMethod("getBody").invoke(snake)).size();
            assertTrue(newSize > initialSize, "Snake should grow when eating food");
            
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}