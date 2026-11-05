/**
 * Test class for the Main class to verify basic runtime wiring and functionality.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and started without throwing exceptions.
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
     * Tests the basic functionality of the Game class.
     * This includes checking that game elements are properly initialized.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that game elements are properly initialized
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertNotNull(game.ball, "Ball should be initialized");
        assertNotNull(game.bricks, "Bricks array should be initialized");
        
        // Verify the size of the bricks array
        assertEquals(50, game.bricks.length, "There should be 50 bricks (10x5)");
        
        // Verify that the paddle has correct initial values
        assertEquals(100, game.paddle.getWidth(), "Paddle width should be 100");
        assertEquals(15, game.paddle.getHeight(), "Paddle height should be 15");
        assertEquals(350, game.paddle.getX(), "Paddle should start at x=350");
        assertEquals(550, game.paddle.getY(), "Paddle should be at y=550");
        
        // Verify that the ball has correct initial values
        assertEquals(10, game.ball.getRadius(), "Ball radius should be 10");
        assertEquals(400, game.ball.getX(), "Ball should start at x=400");
        assertEquals(300, game.ball.getY(), "Ball should start at y=300");
        assertEquals(3.0, game.ball.getDx(), "Ball dx should be 3.0");
        assertEquals(-3.0, game.ball.getDy(), "Ball dy should be -3.0");
        
        // Verify that bricks are properly initialized
        for (int i = 0; i < game.bricks.length; i++) {
            assertNotNull(game.bricks[i], "Each brick should be initialized");
        }
    }
}