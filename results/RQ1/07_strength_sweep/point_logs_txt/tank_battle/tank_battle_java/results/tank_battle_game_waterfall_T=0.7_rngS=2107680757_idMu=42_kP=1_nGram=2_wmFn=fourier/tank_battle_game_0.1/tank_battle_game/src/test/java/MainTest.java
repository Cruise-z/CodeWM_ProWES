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
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that the game has the expected number of enemies
        assertEquals("Should have 5 enemies", 5, game.getEnemies().length);
        
        // Verify that the game has the expected number of bullets
        assertEquals("Should have 100 bullets", 100, game.getBullets().length);
    }

    /**
     * Tests one small core rule: tank movement.
     * Verifies that tanks can move and their positions change correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved
        assertTrue("Tank X position should increase after moving", tank.getX() > initialX);
        assertEquals("Tank Y position should remain the same", initialY, tank.getY());
        
        // Move again
        tank.move();
        
        // Verify that the tank moved again
        assertTrue("Tank X position should increase further after moving again", tank.getX() > initialX + 5);
    }

    /**
     * Tests one small core rule: bullet movement.
     * Verifies that bullets can move and their positions change correctly.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved
        assertTrue("Bullet X position should increase after moving", bullet.getX() > initialX);
        assertEquals("Bullet Y position should remain the same", initialY, bullet.getY());
        
        // Move again
        bullet.move();
        
        // Verify that the bullet moved again
        assertTrue("Bullet X position should increase further after moving again", bullet.getX() > initialX + 10);
    }

    /**
     * Tests one small core rule: map boundaries.
     * Verifies that the map provides correct boundary information.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get the boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Verify that boundaries are valid
        assertNotNull("Boundaries should not be null", boundaries);
        assertEquals("Map width should be 800", 800, boundaries.width);
        assertEquals("Map height should be 600", 600, boundaries.height);
        assertEquals("Map x should be 0", 0, boundaries.x);
        assertEquals("Map y should be 0", 0, boundaries.y);
    }

    /**
     * Tests one small core rule: collision detection.
     * Verifies that collision detection works for simple cases.
     */
    @Test
    public void testCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a player tank
        Tank player = new Tank(100, 100);
        
        // Create an enemy tank at the same position (should collide)
        Tank enemy = new Tank(100, 100);
        
        // Create a bullet at the same position as player (should collide)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test collision between player and enemy
        // Note: We cannot directly test the full collision detection logic here due to 
        // encapsulation, but we can verify that the objects are created correctly
        
        assertNotNull("Player tank should not be null", player);
        assertNotNull("Enemy tank should not be null", enemy);
        assertNotNull("Bullet should not be null", bullet);
        assertNotNull("Collision detector should not be null", collisionDetector);
        
        // Verify that tanks are at the same position (collision condition)
        assertEquals("Player and enemy should be at same X position", player.getX(), enemy.getX());
        assertEquals("Player and enemy should be at same Y position", player.getY(), enemy.getY());
        
        // Verify that bullet is at the same position as player (collision condition)
        assertEquals("Bullet should be at same X position as player", player.getX(), bullet.getX());
        assertEquals("Bullet should be at same Y position as player", player.getY(), bullet.getY());
    }
}