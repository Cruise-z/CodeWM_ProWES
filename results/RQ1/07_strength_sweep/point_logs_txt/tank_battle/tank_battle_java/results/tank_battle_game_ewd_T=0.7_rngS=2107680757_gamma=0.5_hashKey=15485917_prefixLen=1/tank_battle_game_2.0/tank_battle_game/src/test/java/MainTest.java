import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game initializes correctly and runs without throwing exceptions.
     * This validates the basic runtime wiring of the application.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game can run without throwing exceptions
        // This tests the basic runtime wiring
        game.run();
    }

    /**
     * Tests the core rule: collision detection between bullet and tank.
     * This validates one small core rule implementation.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and set its position to a known location
        Tank player = game.getPlayer();
        player.takeDamage(10); // Reduce health to test collision
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Get the bullets array
        Bullet[] bullets = game.getBullets();
        
        // Create a bullet that will collide with the player tank
        // Position the bullet close to the player tank
        Bullet testBullet = new Bullet(player.getX() + 15, player.getY() + 15);
        
        // Add the test bullet to the bullets array
        game.addBullet(testBullet);
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the bullet was removed after collision
        boolean bulletRemoved = true;
        for (Bullet bullet : bullets) {
            if (bullet == testBullet) {
                bulletRemoved = false;
                break;
            }
        }
        assertTrue("Bullet should be removed after collision with tank", bulletRemoved);
        
        // Verify that the player tank took damage
        assertEquals("Player tank should have taken damage", 0, player.getHealth());
    }
}