/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game initializes correctly and that the core logic works as expected.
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
        assertNotNull(main, "Main instance should not be null");
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game instance should not be null");
    }

    /**
     * Test the core game logic by checking that the game initializes correctly
     * and that the initial game state is valid.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game is initially not running
        assertFalse(game.isRunning(), "Game should not be running initially");
        
        // Verify that the paddle is properly initialized
        assertNotNull(game.getPaddle(), "Paddle should not be null");
        
        // Verify that the ball is properly initialized
        assertNotNull(game.getBall(), "Ball should not be null");
        
        // Verify that the bricks array is properly initialized
        assertNotNull(game.getBricks(), "Bricks array should not be null");
        
        // Verify that the bricks array has the correct size
        assertEquals(50, game.getBricks().length, "Bricks array should have 50 elements");
        
        // Verify that the initial paddle position is correct
        assertEquals(350.0, game.getPaddle().getX(), "Paddle X position should be 350.0");
        assertEquals(570.0, game.getPaddle().getY(), "Paddle Y position should be 570.0");
        
        // Verify that the initial ball position is correct
        assertEquals(400.0, game.getBall().getX(), "Ball X position should be 400.0");
        assertEquals(550.0, game.getBall().getY(), "Ball Y position should be 550.0");
        
        // Verify that the initial ball velocity is correct
        assertEquals(2.0, game.getBall().getDX(), "Ball DX should be 2.0");
        assertEquals(-2.0, game.getBall().getDY(), "Ball DY should be -2.0");
    }
}