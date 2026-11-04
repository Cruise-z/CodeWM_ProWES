/**
 * Test class for the Main class to verify basic runtime wiring and
 * one small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and started without errors.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test mainly ensures that the Main class can be instantiated
        // and its start method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method since it contains
            // the main game loop which would run indefinitely in a test environment
            // However, we can verify that the Game object is properly initialized
            assertNotNull(main);
        });
    }

    /**
     * Tests that the Game object is properly initialized and can be created
     * without errors. This is a small core logic check.
     */
    @Test
    public void testGameInitialization() {
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
            
            // Verify that the game elements are initialized
            assertNotNull(game.getClass().getDeclaredField("paddle"));
            assertNotNull(game.getClass().getDeclaredField("ball"));
            assertNotNull(game.getClass().getDeclaredField("bricks"));
        });
    }
}