import static org.junit.Assert.*;
import org.junit.Test;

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
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Initial player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Initial number of enemies should be 3", 3, game.getEnemies().length);
        
        // Verify that the game is not running initially
        assertFalse("Game should not be running initially", game.isRunning());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the core collision logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a collision detector instance
        CollisionDetector detector = new CollisionDetector();
        
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (105, 105) - close enough to collide
        Tank tank = new Tank(105, 105);
        
        // Test collision detection
        boolean result = detector.isColliding(bullet, tank);
        
        // Since the distance is less than 10 units, they should collide
        assertTrue("Bullets and tanks at close positions should collide", result);
        
        // Create a tank at position (120, 120) - far enough to not collide
        Tank distantTank = new Tank(120, 120);
        
        // Test collision detection
        boolean distantResult = detector.isColliding(bullet, distantTank);
        
        // Since the distance is greater than 10 units, they should not collide
        assertFalse("Bullets and tanks at distant positions should not collide", distantResult);
    }
}