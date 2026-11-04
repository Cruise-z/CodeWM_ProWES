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
     * Tests that the game initializes with correct number of enemies.
     */
    @Test
    public void testGameInitialization() {
        // Check that player tank exists
        assertNotNull("Player tank should be initialized", game.getPlayer());
        
        // Check that enemies array is properly initialized
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertEquals("There should be 2 enemies", 2, game.getEnemies().length);
        
        // Check that map is initialized
        assertNotNull("Map should be initialized", game.getMap());
        
        // Check that collision detector is initialized
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        
        // Check that score board is initialized
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests that the tank can be moved and fired.
     */
    @Test
    public void testTankMovementAndFiring() {
        Tank player = game.getPlayer();
        assertNotNull("Player tank should exist", player);
        
        int initialY = player.getY();
        
        // Move the tank
        game.movePlayer();
        
        // Check that tank moved
        assertTrue("Tank should have moved downward", player.getY() > initialY);
        
        // Fire a bullet
        Bullet bullet = player.fire();
        assertNotNull("Bullet should be fired", bullet);
        
        // Check bullet properties
        assertEquals("Bullet should be positioned above tank", 
                     player.getX() + player.getSize() / 2, bullet.getX());
        assertEquals("Bullet should start at tank's y position", 
                     player.getY(), bullet.getY());
    }

    /**
     * Tests that bullet movement works correctly.
     */
    @Test
    public void testBulletMovement() {
        Tank player = game.getPlayer();
        Bullet bullet = player.fire();
        assertNotNull("Bullet should be fired", bullet);
        
        int initialY = bullet.getY();
        
        // Move the bullet
        game.moveBullets();
        
        // Check that bullet moved upward
        assertTrue("Bullet should have moved upward", bullet.getY() < initialY);
    }

    /**
     * Tests that collision detection works for bullets hitting boundaries.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Create a bullet that starts outside the map boundaries
        Bullet bullet = new Bullet(-10, -10);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        game.detectCollisions();
        
        // The bullet should be removed after collision detection
        assertFalse("Bullet should be removed after hitting boundaries", 
                   game.hasBullet(bullet));
    }

    /**
     * Tests that the game can be run without errors.
     */
    @Test
    public void testGameRun() {
        // This test just verifies that run() method doesn't throw an exception
        try {
            game.run();
        } catch (Exception e) {
            fail("Game.run() should not throw an exception: " + e.getMessage());
        }
    }
}