/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game can be initialized and started without exceptions,
 * and that the core game logic works as expected.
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
     * Tests core game logic by verifying that the Game class can be instantiated
     * and that basic game components are properly initialized.
     */
    @Test
    public void testGameCoreLogic() {
        // Create an instance of Game
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game, "Game should be instantiated");
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertNotNull(game.ball, "Ball should be initialized");
        assertNotNull(game.bricks, "Bricks array should be initialized");
        
        // Verify that bricks array has the correct size
        assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
        
        // Verify that each brick in the array is properly initialized
        for (int i = 0; i < game.bricks.length; i++) {
            assertNotNull(game.bricks[i], "Each brick should be initialized");
        }
    }
}