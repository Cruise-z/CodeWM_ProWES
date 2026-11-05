/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the application can be initialized and run without errors,
 * and that the core game logic is functioning as expected.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * MainTest class contains tests for the Main class and core game logic.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring and that the application entry point works.
     */
    @Test
    public void testMainClassInitializationAndGameStart() {
        // Since Main is a simple bootstrapper, we just verify it doesn't throw exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        }, "Main class should initialize and start without throwing exceptions");
    }

    /**
     * Tests core game logic by creating a Game instance and verifying its basic components.
     * This test focuses on ensuring the Game class initializes correctly and contains
     * the expected components with proper default values.
     */
    @Test
    public void testGameInitializationAndComponents() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the game has been initialized with components
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that the paddle exists and has default values
        assertNotNull(game.getPaddle(), "Game should contain a paddle");
        assertEquals(400, game.getPaddle().getX(), "Paddle X position should be 400 by default");
        assertEquals(550, game.getPaddle().getY(), "Paddle Y position should be 550 by default");
        assertEquals(100, game.getPaddle().getWidth(), "Paddle width should be 100 by default");
        assertEquals(10, game.getPaddle().getHeight(), "Paddle height should be 10 by default");
        
        // Verify that the ball exists and has default values
        assertNotNull(game.getBall(), "Game should contain a ball");
        assertEquals(400, game.getBall().getX(), "Ball X position should be 400 by default");
        assertEquals(300, game.getBall().getY(), "Ball Y position should be 300 by default");
        assertEquals(10, game.getBall().getRadius(), "Ball radius should be 10 by default");
        assertEquals(2, game.getBall().getVelocityX(), "Ball velocity X should be 2 by default");
        assertEquals(-2, game.getBall().getVelocityY(), "Ball velocity Y should be -2 by default");
        
        // Verify that the bricks array exists and has the correct size
        assertNotNull(game.getBricks(), "Game should contain bricks array");
        assertEquals(10, game.getBricks().length, "Bricks array should have 10 elements");
        
        // Verify that each brick in the array exists and has default values
        for (int i = 0; i < game.getBricks().length; i++) {
            assertNotNull(game.getBricks()[i], "Each brick in the array should not be null");
            assertEquals(0, game.getBricks()[i].getX(), "Brick X position should be 0 by default");
            assertEquals(0, game.getBricks()[i].getY(), "Brick Y position should be 0 by default");
            assertEquals(75, game.getBricks()[i].getWidth(), "Brick width should be 75 by default");
            assertEquals(20, game.getBricks()[i].getHeight(), "Brick height should be 20 by default");
            assertFalse(game.getBricks()[i].isDestroyed(), "Brick should not be destroyed by default");
        }
    }
}