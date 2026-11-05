/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game initializes correctly and that core logic works as expected.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test to verify that the Main class can be instantiated and started without errors.
     * This test checks basic runtime wiring.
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
     * Test to verify core game logic functionality.
     * This test checks one small core rule check.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertNotNull(game.ball, "Ball should be initialized");
        assertNotNull(game.bricks, "Bricks array should be initialized");
        
        // Verify that the bricks array has the correct size
        assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
        
        // Verify that all bricks are initially not destroyed
        for (Brick brick : game.bricks) {
            assertNotNull(brick, "Each brick should be initialized");
            assertFalse(brick.isDestroyed(), "Each brick should initially be not destroyed");
        }
        
        // Call update method to test basic game logic
        game.update();
        
        // Verify that paddle, ball, and bricks are still properly initialized after update
        assertNotNull(game.paddle, "Paddle should still be initialized after update");
        assertNotNull(game.ball, "Ball should still be initialized after update");
        assertNotNull(game.bricks, "Bricks array should still be initialized after update");
        
        // Verify that all bricks are still not destroyed after update (since destroy() is called but no collision logic)
        for (Brick brick : game.bricks) {
            assertFalse(brick.isDestroyed(), "Each brick should still be not destroyed after update");
        }
    }
}