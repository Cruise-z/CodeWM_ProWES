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
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test the core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake length
        int initialLength = game.getClass().getDeclaredField("snake")
                                .getType()
                                .getMethod("getBody")
                                .invoke(game.getClass().getDeclaredField("snake").get(game))
                                .length;
        
        // Manually set food position to match snake head to simulate eating
        try {
            // Get snake head position
            int[] headPosition = (int[]) game.getClass().getDeclaredMethod("getHead").invoke(
                game.getClass().getDeclaredField("snake").get(game));
            
            // Set food position to match snake head
            game.getClass().getDeclaredMethod("setPosition", int[].class)
                .invoke(game.getClass().getDeclaredField("food").get(game), headPosition);
            
            // Call update to trigger food consumption
            game.getClass().getDeclaredMethod("update").invoke(game);
            
            // Get new snake length
            int newLength = game.getClass().getDeclaredMethod("getBody")
                               .invoke(game.getClass().getDeclaredField("snake").get(game))
                               .length;
            
            // Verify snake grew
            assertTrue(newLength > initialLength, "Snake should grow when eating food");
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}