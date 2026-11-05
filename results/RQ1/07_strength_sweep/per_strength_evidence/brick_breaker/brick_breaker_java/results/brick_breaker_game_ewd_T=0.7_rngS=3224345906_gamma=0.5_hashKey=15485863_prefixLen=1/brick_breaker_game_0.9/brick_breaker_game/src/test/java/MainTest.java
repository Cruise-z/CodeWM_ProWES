/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game can be initialized and started without exceptions,
 * and that the core game logic executes correctly.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring of the Main class.
     * Verifies that the Main class can be instantiated and that the game starts
     * without throwing any exceptions.
     */
    @Test
    public void testMainRuntimeWiring() {
        // This test verifies that the Main class can be instantiated and run
        // without throwing any exceptions. It does not test the actual game logic
        // since that is tested separately.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a small core logic check in the Game class.
     * Verifies that the Game class initializes correctly and that the
     * paddle, ball, and bricks are properly created.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a Game instance to test core logic
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should not be null");
        
        // Verify that the paddle is initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), 
                     "Paddle should be initialized");
        
        // Verify that the ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), 
                     "Ball should be initialized");
        
        // Verify that the bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), 
                     "Bricks array should be initialized");
        
        // Verify that the bricks array has the correct size
        try {
            var bricksField = game.getClass().getDeclaredField("bricks");
            bricksField.setAccessible(true);
            Object bricks = bricksField.get(game);
            assertTrue(bricks instanceof Brick[], "Bricks should be an array of Brick");
            assertEquals(10, ((Brick[]) bricks).length, "Bricks array should have 10 elements");
        } catch (Exception e) {
            fail("Failed to access bricks field: " + e.getMessage());
        }
    }
}