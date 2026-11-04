import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify default values
        assertEquals("Player should start at x=100", 100, game.getPlayer().getX());
        assertEquals("Player should start at y=100", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should be initialized", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " should start at correct x position", 
                        200 + i * 100, game.getEnemies()[i].getX());
            assertEquals("Enemy tank " + i + " should start at y=200", 200, game.getEnemies()[i].getY());
        }
        
        // Verify bullet array size
        assertEquals("Should have 100 bullet slots", 100, game.getBullets().length);
        
        // Verify map dimensions
        assertEquals("Map width should be 800", 800, game.getMap().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getHeight());
    }

    /**
     * Tests one small core rule: bullet movement.
     * This validates the fundamental behavior of bullet physics.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (10, 20)
        Bullet bullet = new Bullet(10, 20);
        
        // Verify initial position
        assertEquals("Bullet should start at x=10", 10, bullet.getX());
        assertEquals("Bullet should start at y=20", 20, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position (should move right by 2 units)
        assertEquals("Bullet should move to x=12 after one move", 12, bullet.getX());
        assertEquals("Bullet y position should remain unchanged", 20, bullet.getY());
        
        // Move again
        bullet.move();
        
        // Verify second position update
        assertEquals("Bullet should move to x=14 after two moves", 14, bullet.getX());
        assertEquals("Bullet y position should remain unchanged", 20, bullet.getY());
    }

    /**
     * Tests one small core rule: tank movement.
     * This validates the fundamental behavior of tank movement.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 60)
        Tank tank = new Tank(50, 60);
        
        // Verify initial position
        assertEquals("Tank should start at x=50", 50, tank.getX());
        assertEquals("Tank should start at y=60", 60, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify updated position (should move right by 1 unit)
        assertEquals("Tank should move to x=51 after one move", 51, tank.getX());
        assertEquals("Tank y position should remain unchanged", 60, tank.getY());
        
        // Move again
        tank.move();
        
        // Verify second position update
        assertEquals("Tank should move to x=52 after two moves", 52, tank.getX());
        assertEquals("Tank y position should remain unchanged", 60, tank.getY());
    }

    /**
     * Tests one small core rule: collision detection between bullet and map boundaries.
     * This validates the boundary checking logic.
     */
    @Test
    public void testBulletMapCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Create a bullet that is outside the map boundaries
        Bullet[] bullets = new Bullet[1];
        bullets[0] = new Bullet(-10, 50); // Bullet positioned outside left boundary
        
        // Create a map with standard dimensions
        Map map = new Map(800, 600);
        
        // Call collision detection
        collisionDetector.detectCollisions(game.getPlayer(), game.getEnemies(), bullets, map);
        
        // Verify that the bullet was removed (set to null)
        assertNull("Bullet outside map should be removed", bullets[0]);
        
        // Test another case - bullet outside top boundary
        bullets[0] = new Bullet(100, -50);
        collisionDetector.detectCollisions(game.getPlayer(), game.getEnemies(), bullets, map);
        assertNull("Bullet above map should be removed", bullets[0]);
        
        // Test case where bullet is inside boundaries - should not be removed
        bullets[0] = new Bullet(400, 300);
        collisionDetector.detectCollisions(game.getPlayer(), game.getEnemies(), bullets, map);
        assertNotNull("Bullet inside map should not be removed", bullets[0]);
    }
}