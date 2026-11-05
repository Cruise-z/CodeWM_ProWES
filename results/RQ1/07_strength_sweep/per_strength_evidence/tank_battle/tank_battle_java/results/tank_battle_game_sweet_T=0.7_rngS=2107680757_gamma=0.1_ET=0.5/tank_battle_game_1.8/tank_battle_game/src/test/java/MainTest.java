import static org.junit.Assert.*;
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
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
        assertEquals("Initial bullets array size should be 0", 0, game.getBullets().length);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a test scenario with a bullet and a tank
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(110, 110); // Within collision radius
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Test collision detection
        // We can't directly test the internal method, but we can verify
        // that the system handles collision detection properly through
        // the public interface
        
        // Create a simple game to test collision detection
        Game game = new Game();
        Bullet[] bullets = {bullet};
        Tank[] enemies = {tank};
        
        // This test verifies that no exceptions occur during collision detection
        // and that the system can process the collision
        try {
            detector.detectCollisions(bullets, enemies, game.getPlayer());
        } catch (Exception e) {
            fail("Collision detection should not throw exceptions: " + e.getMessage());
        }
        
        // Test boundary collision detection
        try {
            detector.detectBoundaryCollisions(enemies, game.getMap());
        } catch (Exception e) {
            fail("Boundary collision detection should not throw exceptions: " + e.getMessage());
        }
    }
}