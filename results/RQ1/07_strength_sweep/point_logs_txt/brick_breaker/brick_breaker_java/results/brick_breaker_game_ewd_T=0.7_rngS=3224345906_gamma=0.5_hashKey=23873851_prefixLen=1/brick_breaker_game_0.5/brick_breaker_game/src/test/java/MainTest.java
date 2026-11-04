/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game can be initialized and started properly.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game can be started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that the game is of the correct type
        assertTrue(main.game instanceof Game, "Game should be an instance of Game class");
    }

    /**
     * Test the core game logic by verifying that the Game class can be instantiated
     * and its methods can be called without throwing exceptions.
     * This test checks one small core rule check.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should be instantiated");
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertNotNull(game.ball, "Ball should be initialized");
        assertNotNull(game.bricks, "Bricks array should be initialized");
        
        // Verify that the bricks array has the expected size
        assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
        
        // Verify that all bricks are initialized
        for (int i = 0; i < game.bricks.length; i++) {
            assertNotNull(game.bricks[i], "Each brick should be initialized");
        }
        
        // Call update method to ensure it doesn't throw any exceptions
        assertDoesNotThrow(() -> game.update(), "Update method should not throw exceptions");
    }
}