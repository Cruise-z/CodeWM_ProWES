import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this tests the basic runtime wiring
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Test that enemies are properly initialized
        assertEquals("Should have 3 enemies", 3, game.getEnemies().length);
        assertEquals("First enemy should start at position (200, 200)", 200, game.getEnemies()[0].getX());
        assertEquals("First enemy should start at position (200, 200)", 200, game.getEnemies()[0].getY());
        
        // Verify initial bullet array is empty
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertEquals("Initial bullets array should be empty", 0, game.getBullets().length);
    }

    /**
     * Tests one small core rule: bullet movement.
     * This validates that bullets move correctly when created and updated.
     */
    @Test
    public void testBulletMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet from the tank
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull("Bullet should be created when firing", bullet);
        assertEquals("Bullet should start at tank's x position", 100, bullet.getX());
        assertEquals("Bullet should start at tank's y position", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly (should move up by 10 units)
        assertEquals("Bullet should move up by 10 units", 90, bullet.getY());
        assertEquals("Bullet x position should remain unchanged", 100, bullet.getX());
    }

    /**
     * Tests one small core rule: tank movement.
     * This validates that tanks move correctly when their move method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals("Tank should start at position (100, 100)", 100, tank.getX());
        assertEquals("Tank should start at position (100, 100)", 100, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify tank moved correctly (should move right by 5 units)
        assertEquals("Tank should move right by 5 units", 105, tank.getX());
        assertEquals("Tank y position should remain unchanged", 100, tank.getY());
    }

    /**
     * Tests one small core rule: map boundaries.
     * This validates that the map correctly identifies points within its boundaries.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map with default size (800x600)
        Map map = new Map();
        
        // Verify map dimensions
        assertEquals("Map width should be 800", 800, map.getWidth());
        assertEquals("Map height should be 600", 600, map.getHeight());
        
        // Test points inside boundaries
        assertTrue("Point (400, 300) should be in bounds", map.isInBounds(400, 300));
        assertTrue("Point (0, 0) should be in bounds", map.isInBounds(0, 0));
        assertTrue("Point (800, 600) should be in bounds", map.isInBounds(800, 600));
        
        // Test points outside boundaries
        assertFalse("Point (-1, 300) should be out of bounds", map.isInBounds(-1, 300));
        assertFalse("Point (400, 601) should be out of bounds", map.isInBounds(400, 601));
        assertFalse("Point (801, 300) should be out of bounds", map.isInBounds(801, 300));
    }
}