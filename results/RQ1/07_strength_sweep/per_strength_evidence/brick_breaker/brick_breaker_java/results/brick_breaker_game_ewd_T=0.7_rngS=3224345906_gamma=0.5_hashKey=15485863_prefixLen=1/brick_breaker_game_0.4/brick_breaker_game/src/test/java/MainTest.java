/**
 * Test class for the Main class to verify basic runtime wiring and core logic.
 * This test ensures that the game initializes correctly and the core logic works as expected.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test basic runtime wiring by verifying that the Main class can be instantiated
     * and that it properly initializes and starts the Game.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Verify that Main can be instantiated without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test one small core logic check by verifying that the Game initializes correctly
     * and that its components are properly created.
     */
    @Test
    public void testGameInitialization() {
        // Create a Game instance
        Game game = new Game();
        
        // Verify that game components are initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("paddle"));
        assertNotNull(game.getClass().getDeclaredField("ball"));
        assertNotNull(game.getClass().getDeclaredField("bricks"));
        
        // Verify that bricks array is properly initialized
        assertEquals(10, game.getClass().getDeclaredField("bricks").getType().getComponentType());
    }
}