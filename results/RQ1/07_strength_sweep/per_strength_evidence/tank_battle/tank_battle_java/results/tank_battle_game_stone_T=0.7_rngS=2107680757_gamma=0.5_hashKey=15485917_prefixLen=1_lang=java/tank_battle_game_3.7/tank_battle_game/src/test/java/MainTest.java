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
    public void testGameInstantiationAndBasicRun() {
        // Verify that Game can be instantiated without exception
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that enemies are initialized
        Tank[] enemies = game.getEnemies();
        assertNotNull("Enemies array should be initialized", enemies);
        assertEquals("Should have 5 enemies", 5, enemies.length);
        
        // Verify that bullets array is initialized
        Bullet[] bullets = game.getBullets();
        assertNotNull("Bullets array should be initialized", bullets);
        assertEquals("Should have 100 bullets capacity", 100, bullets.length);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for collision testing
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(105, 105); // Close enough to collide
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Since we're testing the core rule, we directly test the collision logic
        // This is a simplified test to ensure the collision detection method works
        assertTrue("Collision should be detected when bullet is close to tank",
                detector.isColliding(bullet, player));
        
        // Test with non-colliding objects
        Bullet bullet2 = new Bullet(200, 200); // Far away from tank
        assertFalse("No collision should be detected when bullet is far from tank",
                detector.isColliding(bullet2, player));
    }
}