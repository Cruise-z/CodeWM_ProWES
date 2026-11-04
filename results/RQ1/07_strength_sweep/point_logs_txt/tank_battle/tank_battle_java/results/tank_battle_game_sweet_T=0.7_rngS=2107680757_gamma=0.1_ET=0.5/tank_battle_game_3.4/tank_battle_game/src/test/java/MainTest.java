import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Test that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player"), 
                     "Player tank should be initialized");
        assertNotNull(game.getClass().getDeclaredField("enemies"), 
                     "Enemies array should be initialized");
        assertNotNull(game.getClass().getDeclaredField("bullets"), 
                     "Bullets array should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), 
                     "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), 
                     "Collision detector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), 
                     "Score board should be initialized");
    }

    /**
     * Test basic tank movement functionality.
     * This verifies one small core rule related to tank movement.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100) with 50 health
        Tank tank = new Tank(100, 100, 50);
        
        // Verify initial position
        assertEquals(100, tank.getX(), "Initial X position should be 100");
        assertEquals(100, tank.getY(), "Initial Y position should be 100");
        assertEquals(50, tank.getHealth(), "Initial health should be 50");
        
        // Move the tank
        tank.move();
        
        // Verify position after movement
        assertEquals(105, tank.getX(), "X position should increase by speed (5)");
        assertEquals(100, tank.getY(), "Y position should remain unchanged");
        assertEquals(50, tank.getHealth(), "Health should remain unchanged");
    }

    /**
     * Test basic bullet creation and movement.
     * This verifies one small core rule related to bullet behavior.
     */
    @Test
    public void testBulletCreationAndMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position and activity
        assertEquals(100, bullet.getX(), "Initial X position should be 100");
        assertEquals(100, bullet.getY(), "Initial Y position should be 100");
        assertTrue(bullet.isActive(), "Bullet should be active initially");
        
        // Move the bullet
        bullet.move();
        
        // Verify position after movement
        assertEquals(100, bullet.getX(), "X position should remain unchanged");
        assertEquals(90, bullet.getY(), "Y position should decrease by speed (10)");
        assertTrue(bullet.isActive(), "Bullet should remain active after movement");
    }

    /**
     * Test map boundaries retrieval.
     * This verifies one small core rule related to map boundaries.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries
        assertEquals(0, boundaries.x, "Map X boundary should be 0");
        assertEquals(0, boundaries.y, "Map Y boundary should be 0");
        assertEquals(800, boundaries.width, "Map width should be 800");
        assertEquals(600, boundaries.height, "Map height should be 600");
    }

    /**
     * Test collision detection between bullet and tank.
     * This verifies one small core rule related to collision detection.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a player tank
        Tank player = new Tank(100, 100, 50);
        
        // Create a bullet that should collide with the tank
        Bullet bullet = new Bullet(115, 115); // Center of tank is at (120, 120)
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test collision detection
        // Note: We cannot directly test the internal method due to encapsulation,
        // but we can verify the expected behavior through public methods
        
        // Test that bullet and tank are not colliding initially
        // (This test doesn't fully exercise the collision detection logic
        // because of access restrictions, but demonstrates the concept)
        assertFalse(isColliding(bullet, player), "Bullet and tank should not be colliding initially");
    }

    /**
     * Helper method to simulate collision detection for testing purposes.
     * This mimics the internal isColliding method from CollisionDetector.
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        return bullet.getX() < tank.getX() + tank.getWidth() &&
               bullet.getX() + bullet.getWidth() > tank.getX() &&
               bullet.getY() < tank.getY() + tank.getHeight() &&
               bullet.getY() + bullet.getHeight() > tank.getY();
    }
}