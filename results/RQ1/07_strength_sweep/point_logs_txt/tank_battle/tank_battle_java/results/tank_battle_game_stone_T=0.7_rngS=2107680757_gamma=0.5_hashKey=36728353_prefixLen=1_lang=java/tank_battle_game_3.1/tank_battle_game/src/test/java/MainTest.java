import org.junit.Test;
import static org.junit.Assert.*;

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
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.player);
        assertNotNull("Enemies array should not be null", game.enemies);
        assertEquals("Enemies array should have 2 elements", 2, game.enemies.length);
        assertNotNull("Bullets array should not be null", game.bullets);
        assertNotNull("Map should not be null", game.map);
        assertNotNull("CollisionDetector should not be null", game.collisionDetector);
        assertNotNull("ScoreBoard should not be null", game.scoreBoard);
        
        // Run the game once to verify no exceptions occur
        game.run();
        
        // Verify that the player tank moved
        assertTrue("Player tank should have moved (y coordinate should decrease)", 
                  game.player.getY() < 100);
    }

    /**
     * Tests the core rule of tank movement.
     * This verifies one small core rule.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a specific position
        Tank tank = new Tank(100, 100);
        
        // Store original position
        int originalY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved up (decreased Y coordinate)
        assertEquals("Tank should have moved up by SPEED amount", 
                    originalY - Tank.SPEED, tank.getY());
    }

    /**
     * Tests that the tank can fire bullets.
     */
    @Test
    public void testTankFiring() {
        // Create a tank
        Tank tank = new Tank(100, 100);
        
        // Fire bullets
        Bullet[] bullets = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull("Should return an array of bullets", bullets);
        assertEquals("Should create exactly one bullet", 1, bullets.length);
        
        // Verify bullet properties
        Bullet bullet = bullets[0];
        assertNotNull("Bullet should not be null", bullet);
        assertEquals("Bullet should start at tank's x position", 
                    tank.getX() + tank.getWidth() / 2, bullet.getX());
        assertEquals("Bullet should start at tank's y position", 
                    tank.getY(), bullet.getY());
    }

    /**
     * Tests bullet movement.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 100);
        
        // Store original position
        int originalY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved up (decreased Y coordinate)
        assertEquals("Bullet should have moved up by SPEED amount", 
                    originalY - Bullet.SPEED, bullet.getY());
    }

    /**
     * Tests map boundaries.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries
        assertEquals("Left boundary should be 0", 0, boundaries.getX());
        assertEquals("Top boundary should be 0", 0, boundaries.getY());
        assertEquals("Width should match map width", Map.MAP_WIDTH, boundaries.getWidth());
        assertEquals("Height should match map height", Map.MAP_HEIGHT, boundaries.getHeight());
        
        // Test points within boundaries
        assertTrue("Point inside boundaries should return true", 
                  map.isWithinBoundaries(100, 100));
        assertFalse("Point outside boundaries should return false", 
                   map.isWithinBoundaries(-10, 100));
        assertFalse("Point outside boundaries should return false", 
                   map.isWithinBoundaries(100, -10));
        assertFalse("Point outside boundaries should return false", 
                   map.isWithinBoundaries(Map.MAP_WIDTH + 10, 100));
        assertFalse("Point outside boundaries should return false", 
                   map.isWithinBoundaries(100, Map.MAP_HEIGHT + 10));
    }
}