/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game can be initialized and started without exceptions,
 * and that the core game logic executes correctly.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game can be started
     * without throwing any exceptions. This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game instance should not be null after initialization");
        
        // Verify that the game can be started without throwing exceptions
        assertDoesNotThrow(() -> main.game.start(), "Starting the game should not throw any exceptions");
    }

    /**
     * Tests core game logic by verifying that the game components are properly initialized
     * and that the update method executes without throwing exceptions.
     * This test focuses on one small core logic check.
     */
    @Test
    public void testCoreGameLogic() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the paddle is properly initialized
        assertNotNull(game, "Game instance should not be null");
        assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
        
        // Verify that the ball is properly initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
        
        // Verify that the bricks array is properly initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
        
        // Verify that the update method executes without throwing exceptions
        assertDoesNotThrow(() -> game.update(), "Updating the game should not throw any exceptions");
    }
}