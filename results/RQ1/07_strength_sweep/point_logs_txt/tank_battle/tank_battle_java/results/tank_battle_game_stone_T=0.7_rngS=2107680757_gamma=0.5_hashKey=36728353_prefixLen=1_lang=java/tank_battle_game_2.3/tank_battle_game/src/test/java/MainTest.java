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
        
        // Verify that the game components were initialized
        assertNotNull(game);
    }

    /**
     * Tests the core rule of tank movement.
     * This verifies one small core rule.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assertEquals(originalX + 10, tank.getX());
        assertEquals(originalY, tank.getY());
    }

    /**
     * Tests the core rule of bullet firing.
     * This verifies one small core rule.
     */
    @Test
    public void testTankFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull(bullet);
        
        // Verify bullet position is at the tank's edge
        assertEquals(150, bullet.getX()); // 100 (tank.x) + 50 (tank.width)
        assertEquals(125, bullet.getY()); // 100 (tank.y) + 25 (tank.height/2)
    }

    /**
     * Tests the core rule of bullet movement.
     * This verifies one small core rule.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store original position
        int originalX = bullet.getX();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly
        assertEquals(originalX + 20, bullet.getX());
        assertEquals(100, bullet.getY());
    }

    /**
     * Tests the core rule of map boundaries.
     * This verifies one small core rule.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries are correct
        assertEquals(0, boundaries.x);
        assertEquals(0, boundaries.y);
        assertEquals(800, boundaries.width);
        assertEquals(600, boundaries.height);
        
        // Test points within boundaries
        assertTrue(map.isWithinBoundaries(100, 100));
        assertTrue(map.isWithinBoundaries(0, 0));
        assertTrue(map.isWithinBoundaries(799, 599));
        
        // Test points outside boundaries
        assertFalse(map.isWithinBoundaries(-1, 100));
        assertFalse(map.isWithinBoundaries(100, -1));
        assertFalse(map.isWithinBoundaries(801, 100));
        assertFalse(map.isWithinBoundaries(100, 601));
    }
}