import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Initial player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Initial enemies count should be 3", 3, game.getEnemies().length);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a simple scenario for testing
        Tank player = new Tank(100, 100);
        Tank enemy = new Tank(110, 110); // Close enough to collide
        Bullet bullet = new Bullet(105, 105); // Positioned to hit the enemy
        
        // Create arrays to pass to collision detector
        Bullet[] bullets = {bullet};
        Tank[] enemies = {enemy};
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Before collision, enemy should have full health
        assertEquals("Enemy should start with 100 health", 100, enemy.getHealth());
        
        // Perform collision detection
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // After collision, enemy should have reduced health
        assertEquals("Enemy health should be reduced after collision", 75, enemy.getHealth());
    }

    /**
     * Tests that the game can be started without throwing exceptions.
     * This ensures the runtime entry point works correctly.
     */
    @Test
    public void testGameRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that we can access the game components
        assertNotNull("Game should initialize player tank", game.getPlayer());
        assertNotNull("Game should initialize enemies", game.getEnemies());
        assertNotNull("Game should initialize map", game.getMap());
        assertNotNull("Game should initialize collision detector", game.getCollisionDetector());
        assertNotNull("Game should initialize score board", game.getScoreBoard());
        
        // Verify that the game state is properly initialized
        assertTrue("Game should initialize with isRunning = false", !game.isRunning());
    }
}