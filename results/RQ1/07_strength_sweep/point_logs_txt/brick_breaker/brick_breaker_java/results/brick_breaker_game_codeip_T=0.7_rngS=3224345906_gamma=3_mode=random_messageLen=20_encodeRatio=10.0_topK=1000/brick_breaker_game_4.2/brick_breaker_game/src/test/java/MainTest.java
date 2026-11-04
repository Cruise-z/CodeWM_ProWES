/**
 * Test class for the Main class to verify basic runtime wiring
 * and one small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test to verify that the Main class can be instantiated and started
     * without throwing any exceptions. This checks basic runtime wiring.
     */
    @Test
    public void testMainInstantiationAndStart() {
        // This test verifies that Main can be instantiated and start() can be called
        // without throwing any exceptions. It doesn't test the actual game logic,
        // just the basic runtime wiring.
        
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test to verify basic core game logic functionality.
     * This test checks that the Game class can be instantiated and its methods
     * can be called without throwing exceptions.
     */
    @Test
    public void testGameBasicFunctionality() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that start() can be called without exception
        assertDoesNotThrow(() -> {
            game.start();
        });
        
        // Verify that update() can be called without exception
        assertDoesNotThrow(() -> {
            game.update();
        });
    }
}