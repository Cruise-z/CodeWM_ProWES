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
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Initial player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Initial enemies count should be 3", 3, game.getEnemies().length);
    }

    /**
     * Tests one small core rule: bullet movement.
     * This validates that bullets move correctly after being fired.
     */
    @Test
    public void testBulletMovement() {
        // Create a tank and fire a bullet
        Tank tank = new Tank(100, 100);
        Bullet bullet = tank.fire();
        
        // Verify bullet is created
        assertNotNull("Bullet should not be null", bullet);
        assertEquals("Initial bullet X position should match tank X", 100, bullet.getX());
        assertEquals("Initial bullet Y position should match tank Y", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet X position should have increased by 10", 110, bullet.getX());
        assertEquals("Bullet Y position should remain the same", 100, bullet.getY());
    }

    /**
     * Tests one small core rule: tank movement.
     * This validates that tanks move correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals("Initial tank X position should be 100", 100, tank.getX());
        assertEquals("Initial tank Y position should be 100", 100, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify tank moved correctly
        assertEquals("Tank X position should have increased by 5", 105, tank.getX());
        assertEquals("Tank Y position should remain the same", 100, tank.getY());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates that basic collision logic works.
     */
    @Test
    public void testCollisionDetection() {
        // Create a tank and a bullet at the same position
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create arrays to pass to detectCollisions
        Tank[] enemies = {tank};
        Tank[] allTanks = {tank};
        
        // Check if they collide (should be true with our simple collision logic)
        // Note: We're directly testing the collision logic here since the full
        // detectCollisions method requires more setup, but we verify the core logic
        assertTrue("Bullets and tanks at same position should collide",
                collisionDetector.isCollidingForTest(bullet, tank));
    }
}