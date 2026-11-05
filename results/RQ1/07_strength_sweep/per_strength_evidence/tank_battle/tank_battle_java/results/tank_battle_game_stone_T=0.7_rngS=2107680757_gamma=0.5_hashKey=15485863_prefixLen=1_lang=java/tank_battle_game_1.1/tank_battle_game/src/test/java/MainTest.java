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
    public void testGameInitializationAndBasicRuntime() {
        // Verify that we can create a game instance without exceptions
        Game game = new Game();
        
        // Verify that game entities are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that initial state is correct
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemies are properly initialized
        assertEquals("Should have 3 enemies", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy " + i + " should start at correct position", 200 + i * 100, game.getEnemies()[i].getX());
        }
        
        // Verify initial bullet array is empty
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertEquals("Initially should have no bullets", 0, game.getBullets().length);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100); // Same position as player tank
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertEquals("Should have 1 bullet after adding", 1, game.getBullets().length);
        
        // Create collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that bullet was removed due to collision
        assertEquals("Bullet should be removed after collision", 0, game.getBullets().length);
        
        // Verify that player health decreased
        assertEquals("Player health should decrease by 10", 90, game.getPlayer().getHealth());
    }
}