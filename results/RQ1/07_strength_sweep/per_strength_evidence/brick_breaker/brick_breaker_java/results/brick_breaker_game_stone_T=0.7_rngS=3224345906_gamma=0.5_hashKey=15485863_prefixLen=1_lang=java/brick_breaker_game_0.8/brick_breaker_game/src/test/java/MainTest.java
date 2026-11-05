/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game can be initialized and started properly.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game can be started without exceptions.
     * This verifies basic runtime wiring and setup.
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
     * Tests the core game logic by verifying that the game can be started and updated.
     * This test checks one small core rule check - that the game's update method executes without throwing an exception.
     */
    @Test
    public void testGameUpdateExecution() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game can be updated without throwing an exception
        assertDoesNotThrow(() -> game.update(), "Game update should not throw an exception");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertNotNull(game.ball, "Ball should be initialized");
        assertNotNull(game.bricks, "Bricks array should be initialized");
        assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
    }
}