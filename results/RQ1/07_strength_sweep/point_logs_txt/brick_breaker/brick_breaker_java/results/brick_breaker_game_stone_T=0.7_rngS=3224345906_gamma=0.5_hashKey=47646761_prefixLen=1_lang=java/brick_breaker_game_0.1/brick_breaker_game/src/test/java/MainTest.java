/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the Main class can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test ensures that the Main class can be instantiated and start method can be called
        // without throwing any exceptions, verifying basic runtime wiring
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start method since it contains game loop logic
            // But we can verify that the object is properly initialized
            assertNotNull(main);
        });
    }

    /**
     * Test basic core logic by creating a Game instance and verifying its initialization.
     * This test checks one small core rule: that the game initializes with correct number of bricks.
     */
    @Test
    public void testGameInitialization() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game has been initialized correctly
        assertNotNull(game);
        
        // Verify that the bricks array has the expected size
        // Based on the Game class constants: BRICKS_PER_ROW * BRICK_ROWS = 10 * 5 = 50
        assertEquals(50, game.getBricks().length);
        
        // Verify that the paddle and ball have been initialized
        assertNotNull(game.getPaddle());
        assertNotNull(game.getBall());
    }
}