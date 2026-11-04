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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player tank X position should be 100", 100, game.getPlayer().getX());
        assertEquals("Player tank Y position should be 100", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " X position should be correct", 200 + i * 100, game.getEnemies()[i].getX());
            assertEquals("Enemy tank " + i + " Y position should be 200", 200, game.getEnemies()[i].getY());
        }
    }

    /**
     * Tests one small core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (10, 20)
        Bullet bullet = new Bullet(10, 20);
        
        // Verify initial position
        assertEquals("Bullet X position should be 10", 10, bullet.getX());
        assertEquals("Bullet Y position should be 20", 20, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify new position (should move right by 2 units)
        assertEquals("Bullet X position should be 12 after moving", 12, bullet.getX());
        assertEquals("Bullet Y position should remain 20", 20, bullet.getY());
    }

    /**
     * Tests one small core rule: tank movement.
     * Verifies that tanks move correctly when moved.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 60)
        Tank tank = new Tank(50, 60);
        
        // Verify initial position
        assertEquals("Tank X position should be 50", 50, tank.getX());
        assertEquals("Tank Y position should be 60", 60, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify new position (should move right by 1 unit)
        assertEquals("Tank X position should be 51 after moving", 51, tank.getX());
        assertEquals("Tank Y position should remain 60", 60, tank.getY());
    }

    /**
     * Tests one small core rule: map boundary checking.
     * Verifies that the map correctly identifies positions within boundaries.
     */
    @Test
    public void testMapBoundaryChecking() {
        // Create a map with standard dimensions
        Map map = new Map();
        
        // Verify map dimensions
        assertEquals("Map width should be 800", 800, map.getWidth());
        assertEquals("Map height should be 600", 600, map.getHeight());
        
        // Test positions inside boundaries
        assertTrue("Position (400, 300) should be in bounds", map.isInBounds(400, 300));
        assertTrue("Position (0, 0) should be in bounds", map.isInBounds(0, 0));
        assertTrue("Position (800, 600) should be in bounds", map.isInBounds(800, 600));
        
        // Test positions outside boundaries
        assertFalse("Position (-1, 300) should be out of bounds", map.isInBounds(-1, 300));
        assertFalse("Position (400, 601) should be out of bounds", map.isInBounds(400, 601));
        assertFalse("Position (801, 300) should be out of bounds", map.isInBounds(801, 300));
    }

    /**
     * Tests one small core rule: collision detection between bullet and map boundaries.
     * Verifies that bullets are removed when they go out of bounds.
     */
    @Test
    public void testBulletMapCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a bullet at position (850, 300) which is outside the map
        Bullet bullet = new Bullet(850, 300);
        
        // Create an array of bullets
        Bullet[] bullets = new Bullet[1];
        bullets[0] = bullet;
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Call collision detection
        collisionDetector.detectCollisions(null, null, bullets, map);
        
        // Verify that the bullet was removed (set to null)
        assertNull("Bullet should be null after going out of bounds", bullets[0]);
    }
}