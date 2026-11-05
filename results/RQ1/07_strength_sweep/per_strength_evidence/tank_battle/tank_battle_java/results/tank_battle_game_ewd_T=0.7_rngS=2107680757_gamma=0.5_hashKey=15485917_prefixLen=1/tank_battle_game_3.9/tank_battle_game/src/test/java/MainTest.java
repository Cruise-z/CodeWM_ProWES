import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInstantiationAndBasicRun() {
        // Verify that we can instantiate the game without exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that enemies are properly initialized
        Tank[] enemies = game.getEnemies();
        for (int i = 0; i < enemies.length; i++) {
            assertNotNull("Enemy at index " + i + " should be initialized", enemies[i]);
        }
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a simple game scenario
        Game game = new Game();
        
        // Get game components
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Create a bullet that will collide with player tank
        // Position the bullet so it overlaps with player tank
        Bullet testBullet = new Bullet(player.getX() + 10, player.getY() + 10, 0, 0);
        
        // Add the bullet to the bullets array
        game.addBullet(testBullet);
        
        // Store original health
        int originalHealth = player.getHealth();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that player health decreased
        assertEquals("Player health should decrease after collision", 
                    originalHealth - 10, player.getHealth());
        
        // Verify that bullet was removed
        boolean bulletRemoved = false;
        for (Bullet b : bullets) {
            if (b == testBullet) {
                bulletRemoved = true;
                break;
            }
        }
        assertFalse("Bullet should be removed after collision", bulletRemoved);
    }
}