import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks array should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
        
        // Verify that enemies are properly initialized
        assertEquals(3, game.getEnemies().length, "There should be 3 enemy tanks");
        for (Tank enemy : game.getEnemies()) {
            assertNotNull(enemy, "Each enemy tank should be initialized");
        }
        
        // Run the game once to ensure no exceptions occur
        assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
    }

    /**
     * Test one small core rule: collision detection between tank and bullet.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testTankBulletCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and a bullet at the same position
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Store original health
        int originalHealth = player.getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that player health decreased
        assertEquals(originalHealth - 10, player.getHealth(), 
                     "Player health should decrease by 10 when hit by bullet");
        
        // Verify that the bullet was removed
        Bullet[] bullets = game.getBullets();
        boolean bulletRemoved = true;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assertTrue(bulletRemoved, "Bullet should be removed after collision");
    }
}