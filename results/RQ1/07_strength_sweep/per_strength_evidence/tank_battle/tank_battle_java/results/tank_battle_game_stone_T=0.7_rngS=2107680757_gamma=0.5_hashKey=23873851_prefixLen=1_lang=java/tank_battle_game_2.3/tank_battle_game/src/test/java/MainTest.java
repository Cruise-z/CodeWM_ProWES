import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated successfully", game);
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests the basic core rule: bullet movement.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify the bullet moved upward (y coordinate decreased)
        assertEquals("Bullet should move upward", initialY - 5, bullet.getY());
        
        // Move again and verify
        bullet.move();
        assertEquals("Bullet should move upward again", initialY - 10, bullet.getY());
    }

    /**
     * Tests tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a specific position
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify the tank moved upward (y coordinate decreased)
        assertEquals("Tank should move upward", initialY - 10, tank.getY());
        
        // Move again and verify
        tank.move();
        assertEquals("Tank should move upward again", initialY - 20, tank.getY());
    }

    /**
     * Tests that a tank can fire a bullet.
     */
    @Test
    public void testTankFiring() {
        // Create a tank
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull("Bullet should be fired", bullet);
        
        // Verify the bullet starts at the tank's position
        assertEquals("Bullet x position should match tank's x", tank.getX(), bullet.getX());
        assertEquals("Bullet y position should match tank's y", tank.getY(), bullet.getY());
    }

    /**
     * Tests map boundary checking.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Test positions within bounds
        assertTrue("Position (100, 100) should be within bounds", 
                   map.isWithinBounds(100, 100));
        assertTrue("Position (0, 0) should be within bounds", 
                   map.isWithinBounds(0, 0));
        assertTrue("Position (799, 599) should be within bounds", 
                   map.isWithinBounds(799, 599));
        
        // Test positions outside bounds
        assertFalse("Position (-1, 100) should be outside bounds", 
                    map.isWithinBounds(-1, 100));
        assertFalse("Position (100, -1) should be outside bounds", 
                    map.isWithinBounds(100, -1));
        assertFalse("Position (800, 100) should be outside bounds", 
                    map.isWithinBounds(800, 100));
        assertFalse("Position (100, 600) should be outside bounds", 
                    map.isWithinBounds(100, 600));
    }
}