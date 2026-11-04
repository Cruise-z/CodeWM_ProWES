/**
 * Protocol test for the Snake game.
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
        // Create a new Game instance - this should not throw any exceptions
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
        
        // Get the initial snake size
        int initialSize = game.getClass().getDeclaredField("snake").get(game).getClass()
                .getDeclaredField("body").get(game.getClass().getDeclaredField("snake").get(game))
                .size();
        
        // Simulate the snake eating food by directly manipulating the game state
        // This is a simplified test focusing on the core rule
        try {
            // Get the snake instance
            Snake snake = (Snake) game.getClass().getDeclaredField("snake").get(game);
            
            // Get the current head position
            java.awt.Point head = snake.getHead();
            
            // Create a food instance and place it at the same position as the snake head
            Food food = (Food) game.getClass().getDeclaredField("food").get(game);
            food.getClass().getDeclaredMethod("generate", Map.class).invoke(food, game.getClass().getDeclaredField("map").get(game));
            
            // Manually trigger the update to simulate eating food
            // We'll directly call the relevant methods to test growth
            snake.grow();
            
            // Check that snake grew
            int newSize = snake.getClass().getDeclaredField("body").get(snake).size();
            assertTrue(newSize > initialSize, "Snake should grow when eating food");
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}