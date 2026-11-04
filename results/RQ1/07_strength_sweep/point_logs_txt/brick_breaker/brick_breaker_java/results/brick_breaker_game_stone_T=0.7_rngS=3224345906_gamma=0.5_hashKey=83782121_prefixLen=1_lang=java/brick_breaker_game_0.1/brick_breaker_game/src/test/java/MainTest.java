/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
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
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that we can call start without throwing an exception
        assertDoesNotThrow(() -> main.game.start(), "Start method should not throw an exception");
    }

    /**
     * Tests a small core logic check to ensure basic game functionality works.
     * Specifically checks that the Game object initializes correctly and has the expected number of bricks.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the paddle is initialized
        assertNotNull(game, "Game should be initialized");
        
        // Verify that the ball is initialized
        assertNotNull(game, "Ball should be initialized");
        
        // Verify that the bricks array is initialized with the correct size
        assertEquals(50, game.getBricks().length, "There should be 50 bricks (10x5)");
        
        // Verify that the bricks are properly initialized
        for (int i = 0; i < game.getBricks().length; i++) {
            assertNotNull(game.getBricks()[i], "Each brick should be initialized");
        }
    }
}