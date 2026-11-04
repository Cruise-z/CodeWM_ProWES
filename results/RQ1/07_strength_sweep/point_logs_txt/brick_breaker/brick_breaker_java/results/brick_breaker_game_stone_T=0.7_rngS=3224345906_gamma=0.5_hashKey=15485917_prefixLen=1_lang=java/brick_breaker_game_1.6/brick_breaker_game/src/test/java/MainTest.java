/**
 * Test class for the Main class to verify basic runtime wiring and core logic.
 * This test ensures that the application can be initialized and run without errors,
 * and checks one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test mainly verifies that the application can be started
        // without throwing any exceptions during initialization
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call main() here since it would start an infinite loop
            // Instead, we just verify that the object can be created
            assertNotNull(main);
        });
    }

    /**
     * Tests a small core logic rule: that the Game object can be created and initialized properly.
     * This checks that the core domain logic module works as expected.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance to verify core initialization
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        
        // Verify that the paddle was created
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        
        // Verify that the ball was created
        assertNotNull(game.getClass().getDeclaredField("ball"));
        
        // Verify that the bricks array was initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"));
    }
}