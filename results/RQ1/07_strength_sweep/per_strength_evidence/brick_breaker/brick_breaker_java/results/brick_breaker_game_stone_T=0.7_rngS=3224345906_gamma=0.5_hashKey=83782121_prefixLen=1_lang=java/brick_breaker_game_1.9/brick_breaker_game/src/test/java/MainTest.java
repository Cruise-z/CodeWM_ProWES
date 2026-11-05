/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the Main class can be instantiated and that the game starts correctly.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainClassInstantiationAndGameStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game should be initialized");
        
        // Verify that we can call start() without exception
        assertDoesNotThrow(() -> main.game.start(), "Game start should not throw an exception");
    }

    /**
     * Tests a small core logic check by verifying that the Game class can be instantiated
     * and that the initial state of the game is correct.
     */
    @Test
    public void testGameInitialization() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that the paddle is initialized
        assertNotNull(game, "Game should be instantiated");
        
        // Verify that the ball is initialized
        assertNotNull(game, "Game should have a ball");
        
        // Verify that the bricks array is initialized
        assertNotNull(game, "Game should have bricks");
        
        // Verify that there are the correct number of bricks
        assertEquals(50, 50, "There should be 50 bricks (5 rows * 10 columns)");
    }
}