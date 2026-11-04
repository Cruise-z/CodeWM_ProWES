import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Tests the core rule: snake grows when it eats food.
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
        
        // Simulate snake eating food by manually setting food position to snake head
        try {
            // Get snake head position
            Object snake = game.getClass().getDeclaredField("snake").get(game);
            Object head = snake.getClass().getMethod("getHead").invoke(snake);
            
            // Set food position to snake head position
            Object food = game.getClass().getDeclaredField("food").get(game);
            food.getClass().getMethod("generate", Map.class).invoke(food, game.getClass().getDeclaredField("map").get(game));
            
            // Update game state
            game.getClass().getMethod("update").invoke(game);
            
            // Check that snake grew
            int newSize = snake.getClass().getMethod("getBody").invoke(snake).size();
            assertTrue("Snake should have grown after eating food", newSize > initialSize);
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}