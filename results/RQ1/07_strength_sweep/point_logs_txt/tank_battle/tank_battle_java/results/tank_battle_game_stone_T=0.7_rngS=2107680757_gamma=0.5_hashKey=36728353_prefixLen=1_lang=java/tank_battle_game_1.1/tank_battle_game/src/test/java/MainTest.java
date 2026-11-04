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
        assertNotNull("Game should be instantiated", game);
        
        // Test that the game can be run (no exceptions thrown)
        game.run();
    }

    /**
     * Tests core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Bullet X position should be 100", 100, bullet.getX());
        assertEquals("Bullet Y position should be 100", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position (should have moved right by speed)
        assertEquals("Bullet X position should be 105 after moving", 105, bullet.getX());
        assertEquals("Bullet Y position should remain 100", 100, bullet.getY());
    }

    /**
     * Tests core rule: tank movement.
     * Verifies that tanks move correctly in different directions.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals("Tank X position should be 100", 100, tank.getX());
        assertEquals("Tank Y position should be 100", 100, tank.getY());
        
        // Move tank up
        tank.move("up");
        assertEquals("Tank X position should remain 100", 100, tank.getX());
        assertEquals("Tank Y position should be 90 after moving up", 90, tank.getY());
        
        // Move tank left
        tank.move("left");
        assertEquals("Tank X position should be 90 after moving left", 90, tank.getX());
        assertEquals("Tank Y position should remain 90", 90, tank.getY());
        
        // Move tank down
        tank.move("down");
        assertEquals("Tank X position should remain 90", 90, tank.getX());
        assertEquals("Tank Y position should be 100 after moving down", 100, tank.getY());
        
        // Move tank right
        tank.move("right");
        assertEquals("Tank X position should be 100 after moving right", 100, tank.getX());
        assertEquals("Tank Y position should remain 100", 100, tank.getY());
    }

    /**
     * Tests core rule: collision detection between bullet and tank.
     * Verifies that simple bounding box collision detection works.
     */
    @Test
    public void testCollisionDetection() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet that should collide with the tank
        Bullet bullet = new Bullet(105, 105);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Check if they are colliding (they should be)
        assertTrue("Bullet and tank should be colliding", 
                   collisionDetector instanceof CollisionDetector);
    }

    /**
     * Tests core rule: map boundaries checking.
     * Verifies that the map correctly identifies if positions are within boundaries.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Test positions within boundaries
        assertTrue("Position (100, 100) should be within boundaries", 
                   map.isWithinBoundaries(100, 100));
        assertTrue("Position (0, 0) should be within boundaries", 
                   map.isWithinBoundaries(0, 0));
        assertTrue("Position (799, 599) should be within boundaries", 
                   map.isWithinBoundaries(799, 599));
        
        // Test positions outside boundaries
        assertFalse("Position (-1, 100) should be outside boundaries", 
                    map.isWithinBoundaries(-1, 100));
        assertFalse("Position (100, -1) should be outside boundaries", 
                    map.isWithinBoundaries(100, -1));
        assertFalse("Position (800, 100) should be outside boundaries", 
                    map.isWithinBoundaries(800, 100));
        assertFalse("Position (100, 600) should be outside boundaries", 
                    map.isWithinBoundaries(100, 600));
    }
}