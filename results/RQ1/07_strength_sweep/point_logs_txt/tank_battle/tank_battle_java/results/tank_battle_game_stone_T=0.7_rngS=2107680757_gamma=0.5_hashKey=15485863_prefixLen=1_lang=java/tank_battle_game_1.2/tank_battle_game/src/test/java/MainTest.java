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
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should be initialized", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " should start at correct position", 
                        200 + i * 100, game.getEnemies()[i].getX());
        }
        
        // Verify initial bullet array is empty
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertEquals("Initially should have no bullets", 0, game.getBullets().length);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add bullet to the game
        game.addBullet(bullet);
        
        // Get collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Perform collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the player's health decreased (collision occurred)
        // Note: We're not directly checking health here because it's private,
        // but we can verify through the bullet removal logic
        assertEquals("Bullet should be removed after collision", 0, game.getBullets().length);
    }
}