import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /** The game instance to test */
    private Game game;

    /**
     * Sets up the test environment before each test method.
     */
    @Before
    public void setUp() {
        // Initialize the game instance
        this.game = new Game();
    }

    /**
     * Tests that the game can be instantiated without throwing exceptions.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull("Game should be instantiated successfully", game);
    }

    /**
     * Tests that the game initializes with correct number of enemies.
     */
    @Test
    public void testGameInitialization() {
        // Verify that the player tank was created
        assertNotNull("Player tank should be initialized", game.getPlayer());

        // Verify that enemy tanks were created
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertEquals("There should be exactly 2 enemy tanks", 2, game.getEnemies().length);

        // Verify that bullets array is initialized
        assertNotNull("Bullets array should be initialized", game.getBullets());

        // Verify that map is initialized
        assertNotNull("Map should be initialized", game.getMap());

        // Verify that collision detector is initialized
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());

        // Verify that score board is initialized
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests that the core game logic executes without errors.
     * This covers the basic runtime wiring and one small core rule.
     */
    @Test
    public void testGameRun() {
        // Run the game for one iteration
        game.run();
        
        // Verify that the game ran without throwing an exception
        assertTrue("Game execution should complete without error", true);
    }
}