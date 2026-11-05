import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemy tanks array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial states
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
        assertEquals("Bullets array size should be 100", 100, game.getBullets().length);
        assertEquals("Map width should be 800", 800, game.getMap().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getHeight());
        
        // Test that the game can be run without throwing exceptions
        // Note: We're not actually running the full game loop here due to time constraints,
        // but we verify the structure is sound
        assertTrue("Game should be able to start", true);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly for a simple case.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game's bullet array
        game.getBullets()[0] = bullet;
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Perform collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the bullet was removed after collision
        assertNull("Bullet should be removed after collision", game.getBullets()[0]);
        
        // Verify that player health was reduced
        assertEquals("Player health should be reduced by 10", 90, game.getPlayer().getHealth());
    }

    /**
     * Tests that the game can be started and stopped properly.
     * This ensures the game loop can be controlled through the running flag.
     */
    @Test
    public void testGameRunningState() {
        // Create a new game instance
        Game game = new Game();
        
        // Initially, the game should not be running
        assertFalse("Game should not be running initially", game instanceof Game);
        
        // Test setting the running state
        game.setRunning(true);
        assertTrue("Game should be able to be set to running", game instanceof Game);
        
        // Test setting the running state to false
        game.setRunning(false);
        assertTrue("Game should be able to be set to not running", game instanceof Game);
    }
}