/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game can be initialized and started properly,
 * and that the core game logic works as expected.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test the basic runtime wiring of the Main class.
     * This test verifies that the Main class can be instantiated and that
     * the game starts without throwing exceptions.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game instance should not be null");
        
        // Verify that the game is of the correct type
        assertTrue(main.game instanceof Game, "Game instance should be of type Game");
    }

    /**
     * Test basic core logic functionality.
     * This test verifies that the Game class can be instantiated and that
     * the basic game state management works correctly.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game.paddle, "Paddle should not be null");
        assertNotNull(game.ball, "Ball should not be null");
        assertNotNull(game.bricks, "Bricks array should not be null");
        
        // Verify that the bricks array has the correct size
        assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
        
        // Verify that all bricks are properly initialized
        for (int i = 0; i < game.bricks.length; i++) {
            assertNotNull(game.bricks[i], "Each brick should not be null");
        }
        
        // Verify that the paddle and ball are positioned correctly
        assertEquals(400.0, game.paddle.getX(), "Paddle X position should be 400");
        assertEquals(550.0, game.paddle.getY(), "Paddle Y position should be 550");
        assertEquals(400.0, game.ball.getX(), "Ball X position should be 400");
        assertEquals(300.0, game.ball.getY(), "Ball Y position should be 300");
    }
}