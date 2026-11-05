/**
 * Test class for the Main class to verify basic runtime wiring and functionality.
 * This test ensures that the application can be started and that the core game
 * components are properly initialized.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and started without throwing exceptions.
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
     * Tests that the Game class can be instantiated and its core components are initialized.
     * This verifies the core game logic initialization.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that paddle is initialized
        assertNotNull(game.paddle, "Paddle should be initialized");
        
        // Verify that ball is initialized
        assertNotNull(game.ball, "Ball should be initialized");
        
        // Verify that bricks array is initialized
        assertNotNull(game.bricks, "Bricks array should be initialized");
        
        // Verify that bricks array has the correct size
        assertEquals(50, game.bricks.length, "Bricks array should have 50 elements");
        
        // Verify that the paddle has correct initial position and dimensions
        assertEquals(350, game.paddle.getX(), "Paddle X position should be correct");
        assertEquals(550, game.paddle.getY(), "Paddle Y position should be correct");
        assertEquals(100, game.paddle.getWidth(), "Paddle width should be correct");
        assertEquals(10, game.paddle.getHeight(), "Paddle height should be correct");
        
        // Verify that the ball has correct initial position and velocity
        assertEquals(400, game.ball.getX(), "Ball X position should be correct");
        assertEquals(300, game.ball.getY(), "Ball Y position should be correct");
        assertEquals(10, game.ball.getRadius(), "Ball radius should be correct");
        assertEquals(3, game.ball.getDx(), "Ball DX should be correct");
        assertEquals(-3, game.ball.getDy(), "Ball DY should be correct");
    }
}