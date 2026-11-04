import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that the main entry point works correctly and that
     * the core game components can be initialized and linked together.
     */
    @Test
    public void testGameInitializationAndBasicRuntimeWiring() {
        // Test that we can create a game instance without exceptions
        Game game = new Game();
        
        // Verify that all major components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        assertEquals("First enemy should start at position (200, 200)", 200, game.getEnemies()[0].getX());
        assertEquals("First enemy should start at position (200, 200)", 200, game.getEnemies()[0].getY());
        
        // Verify initial bullet array is empty
        assertEquals("Initial bullets array should be empty", 0, game.getBullets().length);
    }

    /**
     * Tests one small core rule: bullet movement and collision detection.
     * This validates that bullets can be fired and moved correctly,
     * and that simple collision detection works between bullets and tanks.
     */
    @Test
    public void testBulletMovementAndSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Fire a bullet from the player
        Bullet bullet = game.getPlayer().fire();
        assertNotNull("Bullet should be created when firing", bullet);
        
        // Verify bullet starts at player position
        assertEquals("Bullet should start at player x position", game.getPlayer().getX(), bullet.getX());
        assertEquals("Bullet should start at player y position", game.getPlayer().getY(), bullet.getY());
        
        // Move the bullet once
        bullet.move();
        assertEquals("Bullet should move one unit right", game.getPlayer().getX() + 1, bullet.getX());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify bullet is in the game
        assertEquals("Should have one bullet in the game", 1, game.getBullets().length);
        assertSame("Added bullet should be the same reference", bullet, game.getBullets()[0]);
        
        // Test collision detection with a nearby enemy
        Tank enemy = game.getEnemies()[0];
        // Move enemy close to bullet
        enemy.setX(bullet.getX() + 10);  // Place enemy near bullet
        enemy.setY(bullet.getY());       // Same Y coordinate
        
        // Perform collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the enemy health was reduced
        assertTrue("Enemy health should be reduced after collision", enemy.getHealth() < 100);
        
        // Verify that the bullet was removed
        assertEquals("Bullet should be removed after collision", 0, game.getBullets().length);
    }
}