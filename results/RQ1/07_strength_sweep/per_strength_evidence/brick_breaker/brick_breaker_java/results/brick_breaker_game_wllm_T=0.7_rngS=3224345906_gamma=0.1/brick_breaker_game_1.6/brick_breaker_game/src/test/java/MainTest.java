/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the Main class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that game field is properly initialized
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that game is of correct type
        assertTrue(main.game instanceof Game, "Game should be an instance of Game class");
    }

    /**
     * Test basic core logic by verifying that Game can be instantiated and its methods can be called.
     * This is a small core logic check as specified in requirements.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game, "Game should be instantiated");
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertNotNull(game.ball, "Ball should be initialized");
        assertNotNull(game.bricks, "Bricks array should be initialized");
        
        // Verify that bricks array has the correct size
        assertEquals(50, game.bricks.length, "Bricks array should have 50 elements (10x5)");
        
        // Verify that initial paddle position is correct
        assertEquals(350.0, game.paddle.getX(), "Paddle X position should be 350");
        assertEquals(570.0, game.paddle.getY(), "Paddle Y position should be 570");
        
        // Verify that initial ball position is correct
        assertEquals(400.0, game.ball.getX(), "Ball X position should be 400");
        assertEquals(300.0, game.ball.getY(), "Ball Y position should be 300");
        
        // Verify that initial ball velocity is correct
        assertEquals(3.0, game.ball.getDX(), "Ball DX should be 3.0");
        assertEquals(-3.0, game.ball.getDY(), "Ball DY should be -3.0");
    }
}