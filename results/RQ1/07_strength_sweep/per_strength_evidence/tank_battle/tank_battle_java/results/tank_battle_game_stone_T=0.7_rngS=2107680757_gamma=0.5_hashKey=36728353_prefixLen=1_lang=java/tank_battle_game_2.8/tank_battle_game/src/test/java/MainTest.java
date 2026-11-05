import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the tank game.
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
        // Initialize the game for testing
        game = new Game();
    }

    /**
     * Tests that the game can be instantiated without throwing exceptions.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull("Game should be instantiated successfully", game);
    }

    /**
     * Tests that the game initializes with proper entities.
     */
    @Test
    public void testGameInitialization() {
        // Check that the player tank exists
        assertNotNull("Player tank should be initialized", game.getPlayer());
        
        // Check that enemy tanks exist
        assertNotNull("Enemy tanks array should be initialized", game.getEnemies());
        assertTrue("There should be at least one enemy tank", game.getEnemies().length > 0);
        
        // Check that the map is initialized
        assertNotNull("Map should be initialized", game.getMap());
        
        // Check that the collision detector is initialized
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        
        // Check that the score board is initialized
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests that the game run method executes without throwing exceptions.
     */
    @Test
    public void testGameRun() {
        // This test verifies that the run method doesn't throw exceptions
        // It's a basic runtime wiring test
        try {
            game.run();
        } catch (Exception e) {
            fail("Game.run() should not throw exceptions: " + e.getMessage());
        }
    }

    /**
     * Tests core rule: bullet movement.
     * Verifies that bullets move correctly when fired.
     */
    @Test
    public void testBulletMovement() {
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire bullets from the player
        Bullet[] newBullets = player.fire();
        
        // Verify that bullets were fired
        assertNotNull("Bullets should be fired", newBullets);
        assertTrue("At least one bullet should be fired", newBullets.length > 0);
        
        // Check that the bullet moves
        Bullet bullet = newBullets[0];
        int initialY = bullet.getY();
        
        // Simulate bullet movement
        bullet.move();
        
        // Verify that the bullet moved upward
        assertTrue("Bullet should have moved upward", bullet.getY() < initialY);
    }

    /**
     * Tests core rule: tank movement.
     * Verifies that tanks move correctly.
     */
    @Test
    public void testTankMovement() {
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Store initial position
        int initialY = player.getY();
        
        // Move the tank
        player.move();
        
        // Verify that the tank moved upward
        assertTrue("Tank should have moved upward", player.getY() < initialY);
    }
}