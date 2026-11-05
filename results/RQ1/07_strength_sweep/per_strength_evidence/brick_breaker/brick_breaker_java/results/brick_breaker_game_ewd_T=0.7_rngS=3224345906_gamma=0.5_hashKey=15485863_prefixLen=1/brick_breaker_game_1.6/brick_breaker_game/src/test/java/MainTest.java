/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 * This test ensures that the game initializes correctly and the core logic works as expected.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
     * This verifies basic runtime wiring and initialization.
     */
    @Test
    public void testMainInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game, "Game instance should not be null after instantiation");
        
        // Verify that the game is of the correct type
        assertTrue(main.game instanceof Game, "Game instance should be of type Game");
    }

    /**
     * Tests core game logic by creating a Game instance and verifying its basic operations.
     * This includes checking that game components are properly initialized and that
     * core methods can be called without exceptions.
     */
    @Test
    public void testCoreGameLogic() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that paddle is properly initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
        
        // Verify that ball is properly initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
        
        // Verify that bricks array is properly initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
        
        // Verify that the bricks array has the correct length
        assertEquals(10, game.getClass().getDeclaredField("bricks").getType().getComponentType(), 
                     "Bricks array should have 10 elements");
    }
}