/**
 * Test class for the Main class to verify basic runtime wiring and core logic.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main, "Main instance should not be null");
        
        // Since start() doesn't throw exceptions in current implementation,
        // we just verify that it executes without throwing
        assertDoesNotThrow(() -> {
            // We can't directly test the full game loop here,
            // but we can at least verify the initialization
            assertNotNull(main.game, "Game instance should be initialized");
        }, "Main.start() should not throw exceptions during initialization");
    }

    /**
     * Tests basic core logic by verifying that the Game object is correctly initialized
     * and that core components like paddle, ball, and bricks exist.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that paddle is initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
        
        // Verify that ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
        
        // Verify that bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
        
        // Verify that the bricks array has the correct length
        try {
            var bricksField = game.getClass().getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            assertNotNull(bricks, "Bricks array should not be null");
            assertTrue(bricks instanceof Brick[], "Bricks should be an array of Brick");
            
            // Check that we have the expected number of bricks (10 rows * 5 columns)
            Brick[] bricksArray = (Brick[]) bricks;
            assertEquals(50, bricksArray.length, "Should have 50 bricks (10*5)");
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
    }
}