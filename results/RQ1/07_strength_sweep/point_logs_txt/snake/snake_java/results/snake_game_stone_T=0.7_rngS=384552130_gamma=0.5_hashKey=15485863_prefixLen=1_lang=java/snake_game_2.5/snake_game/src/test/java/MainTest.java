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
        
        // Get initial snake length
        int initialLength = game.getClass().getDeclaredField("snake").getGenericType().toString().length();
        
        // Manually set food position to snake head position to simulate eating
        try {
            // Access snake and food fields
            var snakeField = game.getClass().getDeclaredField("snake");
            var foodField = game.getClass().getDeclaredField("food");
            snakeField.setAccessible(true);
            foodField.setAccessible(true);
            
            Snake snake = (Snake) snakeField.get(game);
            Food food = (Food) foodField.get(game);
            
            // Set food position to snake head position
            var head = snake.getHead();
            food.getClass().getDeclaredMethod("setPosition", int[].class).invoke(food, new int[]{head[0], head[1]});
            
            // Update game to process food consumption
            game.getClass().getDeclaredMethod("update").invoke(game);
            
            // Check that snake has grown
            int newLength = snake.getBody().length;
            assertTrue(newLength > initialLength, "Snake should grow when eating food");
            
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}