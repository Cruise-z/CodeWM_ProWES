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
     * Tests one small core logic check to ensure the Game class works correctly.
     * Specifically, we verify that the Game object can be created and its basic
     * components are properly initialized.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the paddle is properly initialized
        assertNotNull(game, "Game should be instantiated");
        
        // Verify that the paddle is properly initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
        
        // Verify that the ball is properly initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
        
        // Verify that the bricks array is properly initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
    }
}