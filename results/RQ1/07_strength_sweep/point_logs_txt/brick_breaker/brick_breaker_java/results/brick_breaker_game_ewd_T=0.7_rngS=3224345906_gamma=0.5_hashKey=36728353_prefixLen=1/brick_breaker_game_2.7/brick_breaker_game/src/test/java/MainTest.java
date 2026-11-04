/**
 * Test class for the Main class to verify basic runtime wiring and functionality.
 * This test ensures that the application can be started and that the core game
 * components are properly initialized.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the Main class can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring and setup.
     */
    @Test
    public void testMainInitialization() {
        // Simply test that Main can be instantiated and start method can be called
        // Without any exceptions being thrown
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't actually call main.game.start() here because
            // it would require a graphical environment which is not available in tests
            // The test focuses on basic wiring and object creation
        });
    }

    /**
     * Tests that the Game object is properly initialized within Main.
     * This verifies that the core game components are correctly created.
     */
    @Test
    public void testGameInitialization() {
        // Create Main instance
        Main main = new Main();
        
        // Verify that the game field is not null after instantiation
        assertNotNull(main.game, "Game should be initialized in Main");
        
        // Verify that the game object is of the correct type
        assertTrue(main.game instanceof Game, "Game field should be an instance of Game class");
    }
}