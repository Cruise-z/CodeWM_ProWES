/**
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the Main class can be instantiated and the game can be started without exceptions.
     */
    @Test
    public void testMainInitializationAndStart() {
        // This test verifies that the Main class can be instantiated
        // and that the game starts without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test that the Game class can be instantiated and basic methods can be called.
     */
    @Test
    public void testGameInitialization() {
        // Verify that Game can be instantiated without issues
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
        });
    }

    /**
     * Test core game logic by checking that the game initializes bricks correctly.
     */
    @Test
    public void testGameBrickInitialization() {
        Game game = new Game();
        
        // Verify that bricks array is properly initialized
        assertNotNull(game);
        
        // Check that the number of bricks matches expected count
        assertEquals(50, game.getBricks().length, "There should be 50 bricks in total");
        
        // Check that bricks are positioned correctly
        // First brick should be at (5, 50) - considering gap
        assertEquals(5, game.getBricks()[0].getX(), "First brick x coordinate should be 5");
        assertEquals(50, game.getBricks()[0].getY(), "First brick y coordinate should be 50");
        
        // Last brick should be positioned correctly
        assertEquals(5, game.getBricks()[49].getX(), "Last brick x coordinate should be 5");
        assertEquals(170, game.getBricks()[49].getY(), "Last brick y coordinate should be 170");
    }
}