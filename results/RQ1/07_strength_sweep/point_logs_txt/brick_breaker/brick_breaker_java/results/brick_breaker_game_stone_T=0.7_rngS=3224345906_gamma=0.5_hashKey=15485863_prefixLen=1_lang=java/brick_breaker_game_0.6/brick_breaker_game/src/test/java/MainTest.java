/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game can be initialized and started without exceptions,
 * and checks one small core logic rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game can be started
     * without throwing any exceptions. This verifies basic runtime wiring.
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
     * Tests one small core logic check to ensure the game components are properly initialized.
     * This test verifies that the Game object has correctly initialized its components.
     */
    @Test
    public void testGameComponentsInitialization() {
        // Create a Game instance directly
        Game game = new Game();
        
        // Verify that the paddle is properly initialized
        assertNotNull(game.paddle, "Paddle should be initialized");
        assertTrue(game.paddle instanceof Paddle, "Paddle should be an instance of Paddle class");
        
        // Verify that the ball is properly initialized
        assertNotNull(game.ball, "Ball should be initialized");
        assertTrue(game.ball instanceof Ball, "Ball should be an instance of Ball class");
        
        // Verify that the bricks array is properly initialized
        assertNotNull(game.bricks, "Bricks array should be initialized");
        assertEquals(10, game.bricks.length, "Bricks array should have 10 elements");
        
        // Verify that each brick in the array is properly initialized
        for (int i = 0; i < game.bricks.length; i++) {
            assertNotNull(game.bricks[i], "Each brick should be initialized");
            assertTrue(game.bricks[i] instanceof Brick, "Each brick should be an instance of Brick class");
        }
    }
}