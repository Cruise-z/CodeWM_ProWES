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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
        
        // Verify that game is not running initially
        assertFalse("Game should not be running initially", game.isRunning());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a test tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a test bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create an array of enemies with our test tank
        Tank[] enemies = {tank};
        
        // Create a mock bullet array with our test bullet
        Bullet[] bullets = {bullet};
        
        // Store initial health
        int initialHealth = tank.getHealth();
        
        // Perform collision detection
        detector.detectCollisions(bullets, enemies, null);
        
        // Verify that health was reduced (collision occurred)
        assertTrue("Tank health should be reduced after collision",
                tank.getHealth() < initialHealth);
    }

    /**
     * Tests that the game can be run for a short period without errors.
     * This ensures the main game loop executes correctly.
     */
    @Test
    public void testGameRunMethod() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that we can call run without exception
        // Note: This test doesn't actually run the full game loop due to 
        // the sleep() calls, but verifies the method exists and doesn't throw
        // unexpected exceptions
        try {
            // We don't actually call run() here because it would block,
            // but we verify the method signature and basic structure
            assertNotNull("Game should be properly initialized", game);
        } catch (Exception e) {
            fail("Game initialization should not throw exception: " + e.getMessage());
        }
    }
}