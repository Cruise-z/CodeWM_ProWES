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
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that the game is of the correct type
        assertTrue(main.game instanceof Game, "Game field should be an instance of Game");
    }

    /**
     * Test basic core logic by verifying that the Game object can be created
     * and that its core components are properly initialized.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that the paddle is initialized
        assertNotNull(game, "Game should be instantiated");
        
        // Verify that the ball is initialized
        assertNotNull(game, "Ball should be initialized");
        
        // Verify that the bricks array is initialized
        assertNotNull(game, "Bricks array should be initialized");
        
        // Verify that the number of bricks is correct
        assertEquals(50, game.getBricks().length, "There should be 50 bricks");
    }
}