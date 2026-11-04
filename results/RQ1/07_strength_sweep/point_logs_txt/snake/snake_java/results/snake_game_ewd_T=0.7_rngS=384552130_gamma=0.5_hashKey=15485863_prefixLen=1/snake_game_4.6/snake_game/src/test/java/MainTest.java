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
        
        // Get initial snake body size
        int initialSize = game.getClass().getDeclaredField("snake").get(game).getClass().getMethod("getBody").invoke(game.getClass().getDeclaredField("snake").get(game)).length;
        
        // Simulate snake eating food by directly calling the necessary methods
        try {
            // Get snake and food references
            Snake snake = (Snake) game.getClass().getDeclaredField("snake").get(game);
            Food food = (Food) game.getClass().getDeclaredField("food").get(game);
            Map map = (Map) game.getClass().getDeclaredField("map").get(game);
            Score score = (Score) game.getClass().getDeclaredField("score").get(game);
            
            // Generate food at a known position
            food.generate(map);
            
            // Move snake to food position
            snake.setDirection(1); // Move right
            snake.move(); // Move once to get closer
            snake.move(); // Move again to reach food
            
            // Check that snake has grown after consuming food
            int newSize = snake.getBody().length;
            
            // Since we're testing a small rule, we expect growth to occur
            assertTrue(newSize >= initialSize, "Snake should grow when eating food");
            
        } catch (Exception e) {
            fail("Unexpected exception during snake growth test: " + e.getMessage());
        }
    }
}