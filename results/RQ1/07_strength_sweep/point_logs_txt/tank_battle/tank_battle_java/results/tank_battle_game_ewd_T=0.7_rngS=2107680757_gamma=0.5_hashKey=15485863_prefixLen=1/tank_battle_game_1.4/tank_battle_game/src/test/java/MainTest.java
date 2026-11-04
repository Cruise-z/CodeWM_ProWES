import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that enemies are initialized
        Tank[] enemies = game.getEnemies();
        assertNotNull("Enemies array should be initialized", enemies);
        assertEquals("Enemies array should have correct size", 10, enemies.length);
        
        // Verify that bullets array is initialized
        Bullet[] bullets = game.getBullets();
        assertNotNull("Bullets array should be initialized", bullets);
        assertEquals("Bullets array should have correct size", 100, bullets.length);
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This verifies the core rule functionality.
     */
    @Test
    public void testCollisionDetectionBetweenBulletAndTank() {
        // Create a simple test scenario
        Bullet bullet = new Bullet(100, 100);
        Tank tank = new Tank(100, 100);
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create arrays to pass to detectCollisions
        Bullet[] bullets = {bullet};
        Tank[] enemies = {tank};
        Tank player = null; // No player for this test
        
        // Call the collision detection method
        detector.detectCollisions(bullets, enemies, player);
        
        // Verify that the tank's health was reduced due to collision
        // Note: Since our simple collision detection uses a fixed radius,
        // and both entities are at the same position, they should collide
        // The tank health should be reduced by 10
        assertEquals("Tank health should be reduced by 10 due to collision", 
                    90, tank.getHealth());
    }

    /**
     * Test the tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assertEquals("Tank X position should increase by MOVE_DISTANCE", 
                    initialX + 10, tank.getX());
        assertEquals("Tank Y position should remain the same", 
                    initialY, tank.getY());
    }

    /**
     * Test the bullet movement functionality.
     */
    @Test
    public void testBulletMovement() {
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly
        assertEquals("Bullet X position should increase by MOVE_DISTANCE", 
                    initialX + 15, bullet.getX());
        assertEquals("Bullet Y position should remain the same", 
                    initialY, bullet.getY());
    }

    /**
     * Test the map boundaries functionality.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Verify map dimensions
        assertEquals("Map width should be 800", 800, boundaries.getWidth());
        assertEquals("Map height should be 600", 600, boundaries.getHeight());
        assertEquals("Map X should be 0", 0, boundaries.getX());
        assertEquals("Map Y should be 0", 0, boundaries.getY());
    }
}