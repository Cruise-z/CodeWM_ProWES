/**
 * Test class for the Main class to verify basic runtime wiring
 * and a small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game starts without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Since Main.main() creates a Game instance and calls start(),
        // we can verify that the game initializes correctly by checking
        // that no exceptions are thrown during initialization
        
        // We don't actually call Main.main() here because it would start
        // an infinite loop. Instead, we verify the Game class can be instantiated
        // which is what Main does internally
        
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
        }, "Game instantiation should not throw an exception");
    }

    /**
     * Test a small core logic check - verifying that the Game initializes
     * bricks correctly.
     */
    @Test
    public void testGameBrickInitialization() {
        Game game = new Game();
        
        // Verify that bricks array is properly initialized
        assertNotNull(game, "Game should be initialized");
        
        // Access the bricks array through reflection since it's private
        // This is a bit of a hack for testing, but necessary due to encapsulation
        try {
            java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            
            assertNotNull(bricks, "Bricks array should not be null");
            assertTrue(java.lang.reflect.Array.getLength(bricks) > 0, "Bricks array should have elements");
            
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
    }
}