import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This validates the basic runtime wiring of the system.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that enemies are properly initialized
        assertTrue("Enemies array should have maximum capacity", game.getEnemies().length == 5);
        
        // Verify that bullets array has maximum capacity
        assertTrue("Bullets array should have maximum capacity", game.getBullets().length == 100);
    }

    /**
     * Tests the core rule of collision detection between bullet and tank.
     * This validates one small core rule of the system.
     */
    @Test
    public void testCollisionDetectionCoreRule() {
        // Create test objects
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(110, 110); // Positioned to collide with player
        Map map = new Map();
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create bullet array for testing
        Bullet[] bullets = new Bullet[100];
        bullets[0] = bullet;
        
        // Create enemy array with one enemy
        Tank[] enemies = new Tank[5];
        enemies[0] = new Tank(150, 150); // Positioned to not collide with bullet
        
        // Run collision detection
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // Verify that bullet was removed due to collision
        assertEquals("Bullet should be removed after collision", null, bullets[0]);
        
        // Verify that player health decreased
        assertEquals("Player health should decrease after collision", 90, player.getHealth());
    }
}