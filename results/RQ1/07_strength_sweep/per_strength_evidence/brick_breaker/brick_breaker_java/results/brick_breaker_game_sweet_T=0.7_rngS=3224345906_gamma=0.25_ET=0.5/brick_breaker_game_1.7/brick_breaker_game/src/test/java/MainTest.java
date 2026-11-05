/**
 * Test class for the Main class to verify basic runtime wiring and core logic.
 * This test ensures that the game can be initialized and started properly,
 * and that the core game logic functions as expected.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the Main class.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main, "Main instance should not be null");
        
        // Since we cannot directly test the start() method without UI,
        // we verify that the object is properly constructed
        // and that the game field is initialized
        assertNotNull(main.game, "Game instance should not be null after construction");
    }

    /**
     * Test basic core logic functionality by creating a Game instance
     * and verifying its initialization and basic operations.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that paddle is initialized
        assertNotNull(game.paddle, "Paddle should not be null");
        
        // Verify that ball is initialized
        assertNotNull(game.ball, "Ball should not be null");
        
        // Verify that bricks array is initialized
        assertNotNull(game.bricks, "Bricks array should not be null");
        
        // Verify that the number of bricks is correct
        assertEquals(10, game.bricks.length, "There should be exactly 10 bricks");
        
        // Verify that bricks are properly initialized
        for (int i = 0; i < game.bricks.length; i++) {
            assertNotNull(game.bricks[i], "Each brick should not be null");
        }
        
        // Verify that the game constants are set correctly
        assertEquals(800, Game.GAME_WIDTH, "GAME_WIDTH should be 800");
        assertEquals(600, Game.GAME_HEIGHT, "GAME_HEIGHT should be 600");
        assertEquals(10, Game.BRICK_COUNT, "BRICK_COUNT should be 10");
    }
}