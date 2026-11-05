import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be successfully instantiated");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks array should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests the core rule of collision detection between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and set it at a known position
        Tank player = game.getPlayer();
        player.setX(100);
        player.setY(100);
        
        // Create a bullet at the same position as the player
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game's bullet array
        game.getBullets()[0] = bullet;
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player took damage
        assertEquals(90, player.getHealth(), "Player health should decrease by 10 after collision");
        
        // Verify that the bullet was removed
        assertNull(game.getBullets()[0], "Bullet should be removed after collision");
    }
}