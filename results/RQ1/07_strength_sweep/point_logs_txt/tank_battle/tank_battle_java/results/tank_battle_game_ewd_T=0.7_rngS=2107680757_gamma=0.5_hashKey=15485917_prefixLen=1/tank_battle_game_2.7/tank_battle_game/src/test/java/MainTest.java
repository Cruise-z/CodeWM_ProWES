import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components can be initialized and connected properly.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that game components are properly initialized
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Verify that enemies are properly initialized
        Tank[] enemies = game.getEnemies();
        assertNotNull(enemies);
        assertEquals(10, enemies.length); // MAX_ENEMIES constant
        
        // Verify that bullets array is properly initialized
        Bullet[] bullets = game.getBullets();
        assertNotNull(bullets);
        assertEquals(100, bullets.length); // MAX_BULLETS constant
        
        // Verify initial player tank properties
        Tank player = game.getPlayer();
        assertNotNull(player);
        assertEquals(100, player.getHealth()); // DEFAULT_HEALTH constant
        
        // Verify initial enemy tank properties
        for (int i = 0; i < enemies.length; i++) {
            assertNotNull(enemies[i]);
            assertEquals(100, enemies[i].getHealth()); // DEFAULT_HEALTH constant
        }
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly for a simple case.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify bullet was added
        Bullet[] bullets = game.getBullets();
        assertNotNull(bullets);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        boolean bulletRemoved = true;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assertTrue("Bullet should be removed after collision with player", bulletRemoved);
        
        // Verify that player health decreased
        assertEquals(90, player.getHealth()); // 100 - 10
    }
}