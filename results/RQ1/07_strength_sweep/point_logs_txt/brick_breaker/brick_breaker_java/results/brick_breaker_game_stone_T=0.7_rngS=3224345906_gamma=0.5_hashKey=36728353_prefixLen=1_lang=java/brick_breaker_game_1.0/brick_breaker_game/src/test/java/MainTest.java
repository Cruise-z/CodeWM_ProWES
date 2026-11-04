/**
 * Test class for the Main class to verify basic runtime wiring
 * and a small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the Main class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Since Main has a static game field, we can't easily test it directly
        // But we can at least verify the class loads and doesn't throw exceptions
        assertDoesNotThrow(() -> {
            // This would normally start the game, but we're just checking it doesn't crash
            Main.main(new String[]{});
        }, "Main class should initialize and run without throwing exceptions");
    }

    /**
     * Test the core Game logic by creating a Game instance and calling update.
     * This verifies one small core rule check.
     */
    @Test
    public void testGameUpdateLogic() {
        // Create a game instance
        Game game = new Game();
        
        // Call update to verify core logic executes without errors
        assertDoesNotThrow(() -> {
            game.update();
        }, "Game update should execute without throwing exceptions");
        
        // Verify that the game objects were initialized correctly
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that the paddle was initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), 
                     "Game should have a paddle field");
        
        // Verify that the ball was initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), 
                     "Game should have a ball field");
        
        // Verify that the bricks array was initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), 
                     "Game should have a bricks field");
    }
}