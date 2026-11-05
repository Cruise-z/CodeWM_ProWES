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
        
        // Verify that game entities are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start with 100 health", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        
        // Verify that the game can be stopped
        game.stop();
        assertFalse("Game should be stopped", game instanceof Game);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This ensures the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that player health decreased due to collision
        assertTrue("Player health should decrease after collision",
                player.getHealth() < 100);
    }
}