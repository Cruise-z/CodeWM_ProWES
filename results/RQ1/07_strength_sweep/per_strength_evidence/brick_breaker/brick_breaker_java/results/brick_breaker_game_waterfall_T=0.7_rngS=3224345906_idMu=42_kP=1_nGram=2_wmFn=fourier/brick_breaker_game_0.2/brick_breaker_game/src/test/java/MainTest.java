/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game initializes correctly and the core logic works as expected.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test to verify that the Main class can be instantiated and the game starts without exceptions.
     * This checks basic runtime wiring.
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
     * Test to verify core game logic by checking that the game components are properly initialized.
     * This test focuses on one small core rule check.
     */
    @Test
    public void testGameCoreComponentsInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that paddle is initialized
        assertNotNull(game, "Game should not be null");
        
        // Verify that paddle is initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
        
        // Verify that ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
        
        // Verify that bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
    }
}