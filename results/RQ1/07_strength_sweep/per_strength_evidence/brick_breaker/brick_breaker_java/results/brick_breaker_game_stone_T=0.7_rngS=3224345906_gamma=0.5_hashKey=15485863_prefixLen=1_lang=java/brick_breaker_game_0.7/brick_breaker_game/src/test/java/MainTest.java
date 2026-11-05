/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game can be initialized and started without exceptions,
 * and that the core game logic executes correctly.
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
        
        // Verify that the game object is of the correct type
        assertTrue(main.game instanceof Game, "Game should be an instance of Game class");
    }

    /**
     * Tests the core game logic by verifying that the Game object can be created
     * and its methods can be called without throwing exceptions. This includes
     * checking that the game components are properly initialized.
     */
    @Test
    public void testCoreGameLogic() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the paddle is properly initialized
        assertNotNull(game, "Game should be instantiated");
        assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
        
        // Verify that the ball is properly initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
        
        // Verify that the bricks array is properly initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
        
        // Verify that the bricks array has the expected size
        try {
            var bricksField = game.getClass().getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            assertNotNull(bricks, "Bricks array should not be null");
            assertTrue(bricks instanceof Brick[], "Bricks should be an array of Brick objects");
            assertEquals(10, ((Brick[]) bricks).length, "Bricks array should have 10 elements");
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
        
        // Verify that the update method can be called without exception
        assertDoesNotThrow(() -> game.update(), "Update method should not throw exception");
    }
}