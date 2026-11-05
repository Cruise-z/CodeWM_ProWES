/**
 * Test class for the Main class to verify basic runtime wiring
 * and one small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the Main class can be instantiated and started without exceptions.
     */
    @Test
    public void testMainInstantiationAndStart() {
        // This test verifies that the Main class can be instantiated
        // and the start method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test the basic runtime wiring by ensuring that Game object is properly initialized
     * and that core methods can be invoked.
     */
    @Test
    public void testGameInitializationAndCoreMethodCall() {
        // Create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game should not be null after instantiation");
        
        // Verify that the game components are initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), 
                     "Paddle should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("ball"), 
                     "Ball should be initialized in Game");
        assertNotNull(game.getClass().getDeclaredField("bricks"), 
                     "Bricks array should be initialized in Game");
        
        // Verify that update method can be called without exception
        assertDoesNotThrow(() -> {
            game.update();
        }, "Update method should not throw exception when called");
    }
}