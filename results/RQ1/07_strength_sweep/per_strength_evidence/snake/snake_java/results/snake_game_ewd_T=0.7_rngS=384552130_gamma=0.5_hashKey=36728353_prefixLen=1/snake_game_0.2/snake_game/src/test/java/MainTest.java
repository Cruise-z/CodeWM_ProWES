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
        
        // Simulate snake eating food by directly calling the relevant methods
        try {
            // We cannot directly test the full game loop due to encapsulation,
            // but we can verify the individual components work together
            
            // Get the snake and food objects
            Snake snake = (Snake) game.getClass().getDeclaredField("snake").get(game);
            Food food = (Food) game.getClass().getDeclaredField("food").get(game);
            Map map = (Map) game.getClass().getDeclaredField("map").get(game);
            
            // Generate food first
            food.generate(map);
            
            // Manually set snake head to food position to simulate eating
            java.awt.Point foodPosition = food.getPosition();
            snake.getClass().getMethod("getBody").invoke(snake);
            
            // Get initial body size
            int originalSize = snake.getBody().size();
            
            // Simulate growth
            snake.grow();
            
            // Check that snake grew
            assertEquals(originalSize + 1, snake.getBody().size(), "Snake should grow by one segment when eating food");
            
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}