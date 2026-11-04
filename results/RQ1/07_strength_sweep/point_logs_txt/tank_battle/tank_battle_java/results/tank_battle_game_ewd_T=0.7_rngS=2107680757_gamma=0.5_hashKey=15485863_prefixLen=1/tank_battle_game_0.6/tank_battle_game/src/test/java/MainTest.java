import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core protocol compliance.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Initial player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Initial enemies count should be 3", 3, game.getEnemies().length);
        
        // Verify that the game can be stopped without issues
        game.stop();
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a tank and a bullet at the same position to force collision
        Tank testTank = new Tank(100, 100);
        Bullet testBullet = new Bullet(100, 100);
        
        // Manually set the bullet in the game
        game.addBullet(testBullet);
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        Bullet[] bullets = game.getBullets();
        assertEquals("Bullet should be removed after collision", 0, bullets.length);
        
        // Verify that tank health decreased
        assertEquals("Tank health should decrease after hit", 90, testTank.getHealth());
    }
}