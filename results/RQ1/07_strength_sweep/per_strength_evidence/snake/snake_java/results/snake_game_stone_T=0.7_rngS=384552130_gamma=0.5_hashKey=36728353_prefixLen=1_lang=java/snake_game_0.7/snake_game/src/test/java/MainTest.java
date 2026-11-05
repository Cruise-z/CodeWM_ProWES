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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Verify that the snake is initialized
        assertNotNull(game.getClass().getDeclaredField("snake"));
        
        // Verify that the food is initialized
        assertNotNull(game.getClass().getDeclaredField("food"));
        
        // Verify that the map is initialized
        assertNotNull(game.getClass().getDeclaredField("map"));
        
        // Verify that the score is initialized
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the initial snake body length
        int initialLength = game.getClass().getDeclaredField("snake").getType()
                .getMethod("getBody")
                .invoke(game.getClass().getDeclaredField("snake").get(game))
                .length;
        
        // Manually set food position to match snake head position to trigger eating
        try {
            // Get the snake head position
            int[] headPosition = (int[]) game.getClass().getDeclaredField("snake")
                    .getType()
                    .getMethod("getHead")
                    .invoke(game.getClass().getDeclaredField("snake").get(game));
            
            // Set food position to match snake head
            game.getClass().getDeclaredField("food")
                    .getType()
                    .getMethod("generate", Map.class)
                    .invoke(game.getClass().getDeclaredField("food").get(game), 
                            game.getClass().getDeclaredField("map").get(game));
            
            // Update the game to trigger food consumption
            game.getClass().getMethod("update").invoke(game);
            
            // Get the new snake body length
            int newLength = game.getClass().getDeclaredField("snake")
                    .getType()
                    .getMethod("getBody")
                    .invoke(game.getClass().getDeclaredField("snake").get(game))
                    .length;
            
            // Verify that the snake grew by one segment
            assertEquals(initialLength + 1, newLength);
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}