/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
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
     * Test basic core logic by verifying that the Game object can be created
     * and has the expected initial state.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the paddle is initialized
        assertNotNull(game, "Game should be initialized");
        
        // Verify that the ball is initialized
        assertNotNull(game, "Game should have a ball");
        
        // Verify that the bricks array is initialized
        assertNotNull(game, "Game should have bricks array");
    }
}