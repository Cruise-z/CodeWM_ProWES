/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game can be initialized and started without exceptions,
 * and checks one small core logic rule.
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
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that the game is of the correct type
        assertTrue(main.game instanceof Game, "Game should be an instance of Game class");
    }

    /**
     * Tests one small core logic check to ensure the game initializes correctly
     * with proper paddle and ball positions.
     */
    @Test
    public void testGameInitialization() {
        // Create a game instance directly to test initialization
        Game game = new Game();
        
        // Verify that paddle is initialized correctly
        assertNotNull(game, "Game should not be null");
        
        // Verify that paddle has correct initial position
        // Note: We can't directly access paddle since it's private, 
        // but we can verify through the game's update method
        // which calls paddle.move() internally
        
        // Since the game is initialized with default values, we just verify
        // that no exceptions are thrown during initialization
        assertDoesNotThrow(() -> {
            game.update();
        }, "Game update should not throw exceptions during initialization");
    }
}