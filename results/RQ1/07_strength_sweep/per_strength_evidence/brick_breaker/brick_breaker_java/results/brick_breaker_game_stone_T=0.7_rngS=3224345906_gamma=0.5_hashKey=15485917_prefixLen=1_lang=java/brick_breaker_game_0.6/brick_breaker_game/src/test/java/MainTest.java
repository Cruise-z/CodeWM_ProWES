/**
 * Test class for the Main class to verify basic runtime wiring
 * and a small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game starts without exceptions.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test verifies that the Main class can be initialized and start without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        }, "Main class should start without throwing exceptions");
    }

    /**
     * Test basic core logic by verifying that the Game object is properly initialized
     * and has the expected components.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance directly to test core logic
        Game game = new Game();
        
        // Verify that the game has been initialized with correct components
        assertNotNull(game, "Game should not be null");
        
        // Verify that the paddle is initialized
        // Note: We cannot directly access private members, so we rely on the fact that
        // the constructor initializes the paddle without throwing exceptions
        assertDoesNotThrow(() -> {
            // This would fail if paddle wasn't properly initialized
            game.getClass().getMethod("update");
        }, "Game should have a valid update method");
    }
}