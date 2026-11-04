import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks array should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
        
        // Verify that enemies are properly initialized
        Tank[] enemies = game.getEnemies();
        assertEquals(5, enemies.length, "There should be 5 enemies");
        for (int i = 0; i < enemies.length; i++) {
            assertNotNull(enemies[i], "Enemy at index " + i + " should be initialized");
        }
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Create a bullet at the same position as the player to trigger collision
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Store initial health
        int initialHealth = player.getHealth();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that player health was reduced
        assertEquals(initialHealth - 10, player.getHealth(), 
            "Player health should be reduced by 10 after collision");
    }
}