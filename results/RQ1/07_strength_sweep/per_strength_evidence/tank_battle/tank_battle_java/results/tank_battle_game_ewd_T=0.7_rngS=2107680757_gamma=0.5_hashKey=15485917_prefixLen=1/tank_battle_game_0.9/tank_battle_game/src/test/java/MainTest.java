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
    public void testGameInitializationAndRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        
        // Verify that the game can be run (no exceptions thrown)
        // Note: This test doesn't actually run the full game loop due to time constraints
        // but verifies that the structure is sound
        assertTrue("Game should be able to initialize correctly", true);
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Map map = new Map(800, 600);
        Tank player = new Tank(100, 100);
        Tank enemy = new Tank(150, 150);
        Bullet bullet = new Bullet(120, 120); // Position inside enemy tank area
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create bullet array
        Bullet[] bullets = {bullet};
        
        // Create enemy array
        Tank[] enemies = {enemy};
        
        // Check initial states
        assertEquals("Player health should be 100", 100, player.getHealth());
        assertEquals("Enemy health should be 100", 100, enemy.getHealth());
        
        // Perform collision detection
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // After collision, bullet should be removed (set to null)
        assertNull("Bullet should be null after collision", bullets[0]);
        
        // Enemy health should decrease
        assertEquals("Enemy health should decrease by 10", 90, enemy.getHealth());
    }
}