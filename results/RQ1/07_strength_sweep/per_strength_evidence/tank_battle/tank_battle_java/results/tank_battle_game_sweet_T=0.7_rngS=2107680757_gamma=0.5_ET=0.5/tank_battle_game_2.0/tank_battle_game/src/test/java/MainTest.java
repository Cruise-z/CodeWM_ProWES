import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemy tanks array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player tank X position should be 100", 100, game.getPlayer().getX());
        assertEquals("Player tank Y position should be 100", 100, game.getPlayer().getY());
        assertEquals("Player tank health should be 100", 100, game.getPlayer().getHealth());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " X position should be correct", 200 + i * 100, game.getEnemies()[i].getX());
            assertEquals("Enemy tank " + i + " Y position should be correct", 200, game.getEnemies()[i].getY());
        }
        
        // Verify map dimensions
        assertEquals("Map width should be 800", 800, game.getMap().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getHeight());
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies that the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.getBullets()[0] = bullet;
        
        // Verify initial state
        assertEquals("Player health should be 100 before collision", 100, game.getPlayer().getHealth());
        
        // Manually trigger collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // After collision detection, player health should be reduced
        assertEquals("Player health should be 90 after collision", 90, game.getPlayer().getHealth());
        
        // Bullet should be removed after collision
        assertNull("Bullet should be null after collision", game.getBullets()[0]);
    }
}