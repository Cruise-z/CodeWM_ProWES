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
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
        assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
    }

    /**
     * Tests one small core rule: collision detection between a bullet and a tank.
     * This validates the collision detection logic works correctly for a simple case.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple test scenario
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create arrays to pass to detectCollisions
        Tank[] enemies = new Tank[0]; // Empty array for this test
        Bullet[] bullets = new Bullet[]{bullet};
        
        // Perform collision detection
        boolean[][] collisions = detector.detectCollisions(player, enemies, bullets);
        
        // Verify that collision was detected
        assertTrue("Collision should be detected between tank and bullet", 
                  collisions[0][0]); // First row is player, first column is first bullet
    }
}