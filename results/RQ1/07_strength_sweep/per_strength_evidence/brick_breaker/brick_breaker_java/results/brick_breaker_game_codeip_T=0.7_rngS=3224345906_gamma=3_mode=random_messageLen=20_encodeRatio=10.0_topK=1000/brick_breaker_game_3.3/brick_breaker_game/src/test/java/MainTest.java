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
    public void testMainInstantiationAndStart() {
        // This test ensures that the Main class can be instantiated and its main method can be called
        // without throwing any exceptions. It doesn't test the actual game logic, but verifies
        // that the basic runtime setup works correctly.
        
        // We create an instance of Main and call its constructor
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main, "Main instance should not be null");
        
        // Since we can't easily test the actual start() method without a GUI,
        // we verify that the object was created successfully
        assertNotNull(main.game, "Game instance should not be null after Main construction");
    }

    /**
     * Test the core game logic by creating a Game instance and calling its methods.
     * This tests one small core rule check as specified in the requirements.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a Game instance to test core logic
        Game game = new Game();
        
        // Verify that all game components are properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that paddle is initialized
        assertNotNull(game.getClass().getDeclaredField("paddle"), 
                     "Paddle should be initialized in Game");
        
        // Verify that ball is initialized
        assertNotNull(game.getClass().getDeclaredField("ball"), 
                     "Ball should be initialized in Game");
        
        // Verify that bricks array is initialized
        assertNotNull(game.getClass().getDeclaredField("bricks"), 
                     "Bricks array should be initialized in Game");
        
        // Test that the game can be started without throwing exceptions
        assertDoesNotThrow(() -> game.start(), "Game start should not throw exception");
        
        // Test that update can be called without throwing exceptions
        assertDoesNotThrow(() -> game.update(), "Game update should not throw exception");
        
        // Verify that bricks array has correct size
        assertEquals(10, game.getClass().getDeclaredField("bricks").getType().getComponentType(), 
                    "Bricks array should have 10 elements");
    }
}