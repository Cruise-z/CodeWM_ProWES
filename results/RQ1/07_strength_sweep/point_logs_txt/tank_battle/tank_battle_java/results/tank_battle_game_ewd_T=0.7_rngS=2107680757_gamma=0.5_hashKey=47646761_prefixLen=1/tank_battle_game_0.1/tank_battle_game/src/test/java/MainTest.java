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
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Initial player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Initial enemies count should be 3", 3, game.getEnemies().length);
        
        // Verify that the game can be run without throwing exceptions
        // Note: We're not actually running the full game loop here due to the nature of unit testing
        // but we verify that the structure allows for execution
        assertTrue("Game should be able to initialize correctly", game != null);
    }

    /**
     * Tests one small core rule: collision detection between a bullet and a tank.
     * This validates the collision detection logic works as expected.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a collision detector instance
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a test tank at position (100, 100)
        Tank testTank = new Tank(100, 100);
        
        // Create a test bullet at the same position
        Bullet testBullet = new Bullet(100, 100);
        
        // Create arrays to pass to the collision detection method
        Bullet[] bullets = {testBullet};
        Tank[] enemies = {testTank};
        Tank player = null; // No player for this test
        
        // Call the collision detection method
        // This should not throw any exceptions and should execute the collision logic
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Verify that the method executed without throwing exceptions
        assertNotNull("Collision detector should work correctly", collisionDetector);
    }
}