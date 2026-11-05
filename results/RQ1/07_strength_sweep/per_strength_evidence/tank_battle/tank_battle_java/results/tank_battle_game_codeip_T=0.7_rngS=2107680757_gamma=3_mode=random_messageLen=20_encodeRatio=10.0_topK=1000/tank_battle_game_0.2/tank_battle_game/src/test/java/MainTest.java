import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components can be properly linked together.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this tests the basic runtime wiring
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Test adding a bullet
        Bullet bullet = new Bullet(50, 50);
        game.addBullet(bullet);
        
        // Verify bullet was added
        Bullet[] bullets = game.getBullets();
        assertEquals("Should have one bullet after adding", 1, bullets.length);
        assertSame("Added bullet should be the same reference", bullet, bullets[0]);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates that the collision detection logic works correctly for a simple case.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank (should collide)
        Bullet bullet = new Bullet(100, 100);
        game.addBullet(bullet);
        
        // Get the collision detector and run collision detection
        CollisionDetector collisionDetector = game.getCollisionDetector();
        collisionDetector.detectCollisions(game);
        
        // Verify that the player's health was reduced (collision occurred)
        // Note: We're assuming the collision detection logic reduces health by 10
        assertEquals("Player health should be reduced by 10 due to collision", 90, game.getPlayer().getHealth());
        
        // Verify that the bullet was removed after collision
        Bullet[] bullets = game.getBullets();
        assertEquals("Bullet should be removed after collision", 0, bullets.length);
    }
}