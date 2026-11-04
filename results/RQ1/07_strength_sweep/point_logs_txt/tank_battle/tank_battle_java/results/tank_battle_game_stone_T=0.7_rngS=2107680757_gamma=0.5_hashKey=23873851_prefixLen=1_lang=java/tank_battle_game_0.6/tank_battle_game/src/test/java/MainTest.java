import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start with default health", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        
        // Verify that bullets array starts empty
        assertArrayEquals("Bullets array should be empty initially", new Bullet[0], game.getBullets());
    }

    /**
     * Tests the core rule of collision detection between a bullet and a tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionCoreRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the collision detector
        CollisionDetector detector = game.getCollisionDetector();
        
        // Verify the bullet exists before collision
        assertEquals("Should have one bullet before collision", 1, game.getBullets().length);
        
        // Run collision detection
        detector.detectCollisions(game);
        
        // Verify that the bullet was removed after collision
        assertEquals("Bullet should be removed after collision", 0, game.getBullets().length);
        
        // Verify that player health decreased
        assertEquals("Player health should decrease after collision", 90, game.getPlayer().getHealth());
    }
}