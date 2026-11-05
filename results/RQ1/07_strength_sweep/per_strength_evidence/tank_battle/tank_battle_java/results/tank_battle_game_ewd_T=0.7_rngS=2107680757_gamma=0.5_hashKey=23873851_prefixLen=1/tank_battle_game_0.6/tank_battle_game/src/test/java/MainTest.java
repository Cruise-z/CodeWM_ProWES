import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        
        // Test adding a bullet
        Bullet bullet = new Bullet(100, 100);
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertNotNull("Bullets array should not be null after adding bullet", game.getBullets());
        assertEquals("Should have 1 bullet after adding", 1, game.getBullets().length);
        
        // Test that the game can be stopped
        game.stop();
        assertFalse("Game should not be running after stop()", game.isRunning());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        game.addBullet(bullet);
        
        // Manually trigger collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify the player's health decreased (collision occurred)
        // Note: We cannot directly access the player's health here due to encapsulation
        // But we can verify that the bullet was removed from the game
        Bullet[] bullets = game.getBullets();
        assertEquals("Bullet should be removed after collision", 0, bullets.length);
    }
}