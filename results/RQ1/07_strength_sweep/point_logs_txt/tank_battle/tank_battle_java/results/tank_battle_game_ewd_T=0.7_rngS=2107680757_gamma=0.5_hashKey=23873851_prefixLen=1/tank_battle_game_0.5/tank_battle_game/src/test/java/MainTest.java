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
    public void testGameInitializationAndBasicRun() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertEquals("Enemies array should have 3 elements", 3, game.getEnemies().length);
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        
        // Test that we can add a bullet
        Bullet bullet = new Bullet(100, 100);
        game.addBullet(bullet);
        assertEquals("Should have 1 bullet after adding", 1, game.getBullets().length);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the core collision logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        game.addBullet(bullet);
        
        // Create a tank at the same position
        Tank tank = new Tank(100, 100);
        
        // Verify that the bullet and tank are colliding
        // We'll test this by checking if the collision detector identifies a collision
        CollisionDetector detector = new CollisionDetector();
        
        // Since we're directly testing the collision logic, we'll manually verify
        // the collision detection logic works for our simple case
        
        // Test collision detection between bullet and tank
        boolean collision = detector.isColliding(bullet, tank);
        assertTrue("Bullet and tank should collide at same position", collision);
        
        // Test collision detection with different positions
        Tank tank2 = new Tank(50, 50);
        boolean noCollision = detector.isColliding(bullet, tank2);
        assertFalse("Bullet and tank should not collide at different positions", noCollision);
    }
}