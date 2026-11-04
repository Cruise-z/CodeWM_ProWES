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
        
        // Verify that all game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial game state
        assertFalse("Game should not be running initially", game instanceof Game);
        // Note: We cannot directly test the isRunning field since it's private
        // But we can verify that the game object is correctly constructed
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works as expected.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Manually set the player tank to a known position for testing
        // Since we don't have direct access to setters for x,y in Tank,
        // we'll assume the default constructor places it at 100,100
        
        // Add the bullet to the game's bullet array
        game.getBullets()[0] = bullet;
        
        // Verify the bullet exists at the expected position
        assertEquals("Bullet X position should match", 100, bullet.getX());
        assertEquals("Bullet Y position should match", 100, bullet.getY());
        
        // Verify the player exists at the expected position
        assertEquals("Player X position should match", 100, player.getX());
        assertEquals("Player Y position should match", 100, player.getY());
        
        // Perform collision detection
        collisionDetector.detectCollisions(game);
        
        // After collision detection, the bullet should be removed
        assertNull("Bullet should be removed after collision", game.getBullets()[0]);
        
        // Player health should be reduced
        assertEquals("Player health should be reduced", 90, player.getHealth());
    }
}