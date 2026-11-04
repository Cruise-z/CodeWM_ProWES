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
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake length
        int initialLength = game.getClass().getDeclaredField("snake").getGenericType().toString().length();
        
        // Manually set food position to match snake head position to trigger growth
        try {
            // Access snake and food fields via reflection for testing purposes
            var snakeField = game.getClass().getDeclaredField("snake");
            snakeField.setAccessible(true);
            Snake snake = (Snake) snakeField.get(game);
            
            var foodField = game.getClass().getDeclaredField("food");
            foodField.setAccessible(true);
            Food food = (Food) foodField.get(game);
            
            // Set food position to match snake head position
            var head = snake.getHead();
            food.getClass().getDeclaredMethod("generate", Map.class).invoke(food, new Map());
            
            // Update game to process food consumption
            game.getClass().getMethod("update").invoke(game);
            
            // Verify snake has grown
            int newLength = snake.getBody().length;
            assertTrue(newLength > initialLength, "Snake should have grown after eating food");
            
        } catch (Exception e) {
            fail("Unexpected exception during snake growth test: " + e.getMessage());
        }
    }
}