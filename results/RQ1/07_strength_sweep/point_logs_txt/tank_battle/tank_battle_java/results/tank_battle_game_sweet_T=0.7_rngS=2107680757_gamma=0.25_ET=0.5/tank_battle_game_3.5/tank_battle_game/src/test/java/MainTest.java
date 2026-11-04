import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game can be run without throwing exceptions
        // Note: This test doesn't actually run the full game loop due to
        // the simplified nature of the implementation, but verifies that
        // the structure is sound
        try {
            // We're not calling run() directly because it contains a infinite loop
            // Instead, we verify the structure is correct
            assertTrue("Game should have valid player tank", game.getPlayer().getX() >= 0);
            assertTrue("Game should have valid player tank", game.getPlayer().getY() >= 0);
        } catch (Exception e) {
            fail("Game initialization or basic functionality failed: " + e.getMessage());
        }
    }

    /**
     * Test the core rule: collision detection between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for collision testing
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(105, 105); // Close enough to collide
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create arrays to hold our entities
        Bullet[] bullets = new Bullet[10];
        bullets[0] = bullet;
        Tank[] enemies = new Tank[10];
        enemies[0] = new Tank(120, 120); // Not close enough to collide
        
        // Create a map
        Map map = new Map();
        
        // Test the collision detection
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // Verify that the bullet was removed due to collision with player
        assertNull("Bullet should be removed after collision", bullets[0]);
    }
}