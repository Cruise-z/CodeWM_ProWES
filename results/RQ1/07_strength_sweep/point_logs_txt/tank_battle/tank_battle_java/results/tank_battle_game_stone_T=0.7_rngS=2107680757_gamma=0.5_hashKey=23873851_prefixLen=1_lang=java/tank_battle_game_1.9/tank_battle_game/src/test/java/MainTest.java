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
     * Test that the main class can be instantiated and run without errors.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInstantiation() {
        // Simply verify that Main class can be instantiated and run
        // without throwing exceptions
        assertNotNull(new Main());
    }

    /**
     * Test core game logic with a simple scenario.
     * Verifies that tank movement and firing works correctly.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX());
        assertEquals(100, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify position after moving
        assertEquals(105, tank.getX()); // SPEED is 5
        assertEquals(100, tank.getY());
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet);
        assertEquals(100, bullet.getX()); // Bullet starts at tank's position
        assertEquals(100, bullet.getY());
        
        // Move bullet
        bullet.move();
        
        // Verify bullet position after moving
        assertEquals(110, bullet.getX()); // SPEED is 10
        assertEquals(100, bullet.getY());
    }

    /**
     * Test map boundaries.
     * Verifies that map provides correct boundaries.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Verify map dimensions
        assertEquals(0, boundaries.x);
        assertEquals(0, boundaries.y);
        assertEquals(800, boundaries.width);
        assertEquals(600, boundaries.height);
    }

    /**
     * Test collision detection between bullet and tank.
     * This tests one small core rule.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get player tank
        Tank player = game.getPlayer();
        
        // Verify player health before collision
        assertEquals(100, player.getHealth());
        
        // Create a bullet that will collide with player tank
        // Position the bullet close enough to player tank (assumed 20x20)
        Bullet bullet = new Bullet(100, 100);
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Manually trigger collision detection
        CollisionDetector detector = new CollisionDetector();
        detector.detectCollisions(game);
        
        // Verify player health decreased
        assertEquals(90, player.getHealth());
    }
}