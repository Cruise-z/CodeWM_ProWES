import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create and run the game - this should not throw any exceptions
        Game game = new Game();
        game.run();
        
        // Verify that game entities were properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests the core rule of collision detection between tank and bullet.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create a bullet that is close to the player (should collide)
        Bullet collidingBullet = new Bullet(player.getX() - 5, player.getY());
        
        // Add the bullet to the game
        game.addBullet(collidingBullet);
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the player took damage (health decreased)
        assertTrue("Player health should decrease after collision",
                player.getHealth() < 100);
        
        // Verify that the bullet was removed
        Bullet[] bullets = game.getBullets();
        boolean bulletRemoved = true;
        for (Bullet bullet : bullets) {
            if (bullet != null && bullet == collidingBullet) {
                bulletRemoved = false;
                break;
            }
        }
        assertTrue("Colliding bullet should be removed after collision", bulletRemoved);
    }
}