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
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that the game has default values set correctly
        assertEquals("Player tank should start at x=100", 100, game.getPlayer().getX());
        assertEquals("Player tank should start at y=100", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are created
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
        }
        
        // Verify initial bullet array is empty
        assertEquals("Initial bullets array should be empty", 0, game.getBullets().length);
        
        // Verify map dimensions
        assertEquals("Map width should be 800", 800, game.getMap().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getHeight());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the core collision detection logic works as expected.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        // This should result in a collision
        Bullet testBullet = new Bullet(100, 100); // Same position as player tank
        
        // Add the bullet to the game
        game.addBullet(testBullet);
        
        // Get the original player health
        int originalHealth = game.getPlayer().getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player health decreased
        assertEquals("Player health should decrease by 10 after collision",
                originalHealth - 10, game.getPlayer().getHealth());
        
        // Verify that the bullet was removed
        assertEquals("Bullet should be removed after collision", 0, game.getBullets().length);
    }
}