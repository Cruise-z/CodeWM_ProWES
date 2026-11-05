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
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertFalse("Game should not be running initially", game.isRunning());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at a known position
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at a known position that should collide with the bullet
        Tank tank = new Tank(102, 102); // Position close enough to collide
        
        // Add the bullet to the game's bullet array
        game.addBullet(bullet);
        
        // Manually call collision detection to test the rule
        game.detectCollisionsForTesting();
        
        // Verify that the tank's health was reduced
        assertTrue("Tank health should be reduced after collision", tank.getHealth() < 100);
    }
}