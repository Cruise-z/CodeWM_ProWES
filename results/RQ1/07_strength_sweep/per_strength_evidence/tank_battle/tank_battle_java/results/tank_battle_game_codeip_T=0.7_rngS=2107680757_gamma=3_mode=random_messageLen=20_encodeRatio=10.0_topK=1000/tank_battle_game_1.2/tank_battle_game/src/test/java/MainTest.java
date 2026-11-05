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
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated successfully", game);
        
        // Test that run method doesn't throw exceptions
        // Note: run() currently does only one tick, so this is a basic sanity check
        game.run();
    }

    /**
     * Tests core collision detection rule.
     * Verifies that a bullet collides with a tank when close enough.
     */
    @Test
    public void testCollisionDetection() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at position (100, 100) - same position
        Bullet bullet = new Bullet(100, 100);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create arrays to hold entities
        Bullet[] bullets = new Bullet[1];
        bullets[0] = bullet;
        
        Tank[] enemies = new Tank[1];
        enemies[0] = tank;
        
        Tank player = null; // No player for this test
        
        // Run collision detection
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Verify that the bullet was removed due to collision
        assertNull("Bullet should be removed after collision", bullets[0]);
        
        // Verify that tank took damage
        assertEquals("Tank should have taken damage", 90, tank.getHealth());
    }

    /**
     * Tests basic tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move tank
        tank.move();
        
        // Verify position changed correctly
        assertEquals("Tank X position should increase by move distance", 
                     originalX + 10, tank.getX());
        assertEquals("Tank Y position should remain same", 
                     originalY, tank.getY());
    }

    /**
     * Tests bullet movement functionality.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store original position
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move bullet
        bullet.move();
        
        // Verify position changed correctly
        assertEquals("Bullet X position should remain same", 
                     originalX, bullet.getX());
        assertEquals("Bullet Y position should decrease by speed", 
                     originalY - 5, bullet.getY());
    }

    /**
     * Tests map boundary checking functionality.
     */
    @Test
    public void testMapBoundaries() {
        // Create a default map
        Map map = new Map();
        
        // Test point within bounds
        assertTrue("Point (400, 300) should be within map boundaries", 
                   map.isWithinBounds(400, 300));
        
        // Test point outside bounds
        assertFalse("Point (900, 300) should be outside map boundaries", 
                    map.isWithinBounds(900, 300));
        
        // Test boundary points
        assertTrue("Point (0, 0) should be within map boundaries", 
                   map.isWithinBounds(0, 0));
        assertTrue("Point (800, 600) should be within map boundaries", 
                   map.isWithinBounds(800, 600));
    }
}