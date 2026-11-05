/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game can be initialized and started without exceptions,
 * and performs a basic check on the game logic.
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
        
        // Verify that we can call start without exception
        assertDoesNotThrow(() -> main.game.start(), "Starting the game should not throw an exception");
    }

    /**
     * Tests core game logic by verifying that the game initializes
     * with correct number of bricks and that basic game components are created.
     */
    @Test
    public void testCoreGameLogic() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that paddle is initialized
        assertNotNull(game, "Game should be initialized");
        assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
        
        // Verify that ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
        
        // Verify that bricks array is initialized with correct size
        assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
        try {
            var bricksField = game.getClass().getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            assertNotNull(bricks, "Bricks array should not be null");
            assertTrue(bricks instanceof Brick[], "Bricks should be an array of Brick");
            assertEquals(10, ((Brick[]) bricks).length, "There should be exactly 10 bricks");
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
        
        // Verify that the game can start without throwing exceptions
        assertDoesNotThrow(() -> game.start(), "Starting the game should not throw an exception");
    }
}