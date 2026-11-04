import org.junit.Test;
import static org.junit.Assert.*;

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
        // Create a new Game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Run the game once - this should not throw any exceptions
        game.run();
        
        // Verify that the game components were initialized correctly
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests the core collision detection rule.
     * Specifically tests that a bullet collides with a tank.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create a bullet that should collide with the player tank
        // Position the bullet at the player's position
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Check if the bullet collides with the player tank
        boolean collisionDetected = collisionDetector.isColliding(player, bullet);
        
        // Assert that a collision is detected (since they overlap)
        assertTrue("Bullet should collide with player tank", collisionDetected);
    }
}