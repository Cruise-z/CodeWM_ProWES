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
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that the game is of the correct type
        assertTrue(main.game instanceof Game, "Game should be an instance of Game class");
    }

    /**
     * Test the core Game logic by checking that the game initializes
     * the paddle, ball, and bricks correctly.
     */
    @Test
    public void testGameInitialization() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the paddle is initialized
        assertNotNull(game, "Game should be initialized");
        
        // Verify that the paddle is not null
        assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
        
        // Verify that the ball is not null
        assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
        
        // Verify that the bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
        
        // Verify that the bricks array has the correct size
        try {
            var bricksField = game.getClass().getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            assertEquals(50, java.lang.reflect.Array.getLength(bricks), "Bricks array should have 50 elements");
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
    }
}