import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial player tank properties
        Tank player = game.getPlayer();
        assertEquals("Player tank x position should be 100", 100, player.getX());
        assertEquals("Player tank y position should be 100", 100, player.getY());
        assertEquals("Player tank health should be 50", 50, player.getHealth());
        
        // Verify initial enemy tank properties
        Tank[] enemies = game.getEnemies();
        assertEquals("There should be 3 enemy tanks", 3, enemies.length);
        assertEquals("First enemy tank x position should be 200", 200, enemies[0].getX());
        assertEquals("First enemy tank y position should be 200", 200, enemies[0].getY());
        assertEquals("First enemy tank health should be 50", 50, enemies[0].getHealth());
        
        // Verify initial bullet array size
        Bullet[] bullets = game.getBullets();
        assertEquals("Bullet array should have capacity for 100 bullets", 100, bullets.length);
    }

    /**
     * Tests one small core rule: bullet movement and collision detection.
     */
    @Test
    public void testBulletMovementAndCollision() {
        // Create a new game instance
        Game game = new Game();
        
        // Fire a bullet from the player
        Bullet playerBullet = game.getPlayer().fire();
        assertNotNull("Player bullet should not be null after firing", playerBullet);
        
        // Add the bullet to the game
        game.addBullet(playerBullet);
        
        // Move all bullets once
        game.moveAllBullets();
        
        // Verify bullet has moved
        assertEquals("Bullet x position should have increased by 15", 
                     115, playerBullet.getX()); // 100 (initial) + 15 (movement)
        assertEquals("Bullet y position should remain the same", 
                     100, playerBullet.getY()); // No change in Y
        
        // Create an enemy tank at a known position
        Tank enemy = new Tank(120, 100, 50);
        
        // Manually set up the game state for collision testing
        game.getEnemies()[0] = enemy;
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        Bullet[] bullets = game.getBullets();
        assertNull("Bullet should be null after collision", bullets[0]);
        
        // Verify that enemy health was reduced
        assertEquals("Enemy health should be reduced by 10", 40, enemy.getHealth());
    }
}