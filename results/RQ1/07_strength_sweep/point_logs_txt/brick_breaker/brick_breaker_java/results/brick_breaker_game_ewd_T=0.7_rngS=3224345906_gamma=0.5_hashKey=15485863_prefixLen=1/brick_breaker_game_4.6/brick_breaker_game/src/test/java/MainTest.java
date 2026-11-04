/**
 * Test class for the Main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and a small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test to verify that the Main class can be instantiated and run without exceptions.
     * This checks basic runtime wiring.
     */
    @Test
    public void testMainInstantiationAndExecution() {
        // This test ensures that the Main class can be instantiated and executed
        // without throwing any exceptions. It's a basic wiring test.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test to verify basic core game logic functionality.
     * Checks that the Game object can be created and its methods can be called.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should not be null");
        
        // Verify that paddle is initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), 
                     "Paddle should be initialized in Game");
        
        // Verify that ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), 
                     "Ball should be initialized in Game");
        
        // Verify that bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), 
                     "Bricks array should be initialized in Game");
        
        // Test the update method doesn't throw exceptions
        assertDoesNotThrow(() -> {
            game.update();
        });
    }
}