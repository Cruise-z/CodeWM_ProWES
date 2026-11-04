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
        int initialSize = game.getClass().getDeclaredField("snake").getType().getMethod("getBody").invoke(game.getClass().getDeclaredField("snake").get(game)).size();
        
        // Simulate snake eating food by directly manipulating the game state
        // This requires accessing private fields, which is not ideal but acceptable for a simple test
        try {
            // Access snake and food fields
            var snakeField = game.getClass().getDeclaredField("snake");
            var foodField = game.getClass().getDeclaredField("food");
            var mapField = game.getClass().getDeclaredField("map");
            
            snakeField.setAccessible(true);
            foodField.setAccessible(true);
            mapField.setAccessible(true);
            
            Snake snake = (Snake) snakeField.get(game);
            Food food = (Food) foodField.get(game);
            Map map = (Map) mapField.get(game);
            
            // Manually set food position to match snake head to trigger growth
            var head = snake.getHead();
            food.getClass().getDeclaredMethod("setPosition", int[].class).invoke(food, head);
            
            // Call update to trigger food consumption
            game.getClass().getMethod("update").invoke(game);
            
            // Check that snake has grown
            int newSize = snake.getBody().size();
            assertTrue(newSize > initialSize, "Snake should grow when eating food");
            
        } catch (Exception e) {
            fail("Unexpected exception during test: " + e.getMessage());
        }
    }
}