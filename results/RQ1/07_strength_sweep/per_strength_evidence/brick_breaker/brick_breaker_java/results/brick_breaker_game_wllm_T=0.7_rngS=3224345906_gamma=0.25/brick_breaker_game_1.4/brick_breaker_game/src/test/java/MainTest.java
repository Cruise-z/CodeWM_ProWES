/**
 * Test class for the Main class to verify basic runtime wiring and core logic.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game can be started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main, "Main instance should not be null");
        
        // Since start() doesn't throw exceptions in the current implementation,
        // we can verify that the method executes without throwing exceptions
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.start();
        }, "Starting the game should not throw any exceptions");
    }

    /**
     * Tests a small core logic check: verifying that the Game instance is properly initialized
     * with required components (paddle, ball, bricks).
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the game has been initialized with required components
        assertNotNull(game, "Game instance should not be null");
        
        // Access the private fields through reflection to verify initialization
        try {
            java.lang.reflect.Field paddleField = Game.class.getDeclaredField("paddle");
            paddleField.setAccessible(true);
            Object paddle = paddleField.get(game);
            assertNotNull(paddle, "Paddle should be initialized");
            
            java.lang.reflect.Field ballField = Game.class.getDeclaredField("ball");
            ballField.setAccessible(true);
            Object ball = ballField.get(game);
            assertNotNull(ball, "Ball should be initialized");
            
            java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            assertNotNull(bricks, "Bricks array should be initialized");
            
        } catch (Exception e) {
            fail("Failed to access private fields of Game class: " + e.getMessage());
        }
    }
}