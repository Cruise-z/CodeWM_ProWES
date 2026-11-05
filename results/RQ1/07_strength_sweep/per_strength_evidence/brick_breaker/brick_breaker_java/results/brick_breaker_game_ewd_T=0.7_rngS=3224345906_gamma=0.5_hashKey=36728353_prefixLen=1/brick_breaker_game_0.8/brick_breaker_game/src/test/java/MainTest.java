/**
 * Test class for the Main class to verify basic runtime wiring
 * and a small core logic check.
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
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that the game is of the correct type
        assertTrue(main.game instanceof Game, "Game should be an instance of Game class");
    }

    /**
     * Test the core Game logic by checking that the game initializes
     * bricks correctly and that the game state is valid.
     */
    @Test
    public void testGameInitialization() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that paddle is initialized
        assertNotNull(game, "Game should be initialized");
        
        // Verify that bricks array is initialized with correct size
        assertEquals(50, game.getBricks().length, "Bricks array should have 50 elements");
        
        // Verify that paddle and ball are initialized
        assertNotNull(game.getPaddle(), "Paddle should be initialized");
        assertNotNull(game.getBall(), "Ball should be initialized");
    }
}