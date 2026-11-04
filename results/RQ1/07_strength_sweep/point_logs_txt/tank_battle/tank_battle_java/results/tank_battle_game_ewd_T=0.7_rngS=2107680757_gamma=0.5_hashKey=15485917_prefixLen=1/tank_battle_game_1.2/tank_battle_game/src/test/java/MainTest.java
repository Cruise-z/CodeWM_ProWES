import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemy tanks", 3, game.getEnemies().length);
        
        // Verify that the game is not running initially
        assertFalse("Game should not be running initially", game.isRunning());
    }

    /**
     * Tests the core rule of bullet movement and collision detection.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletMovementAndCollisionDetection() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        
        // Verify bullet was created and has correct initial position
        assertNotNull("Bullet should not be null", bullet);
        assertEquals("Bullet X position should match player X", player.getX(), bullet.getX());
        assertEquals("Bullet Y position should match player Y", player.getY(), bullet.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify bullet was added
        Bullet[] bullets = game.getBullets();
        assertEquals("There should be 1 bullet in the game", 1, bullets.length);
        assertSame("Added bullet should be the same reference", bullet, bullets[0]);
        
        // Move the bullet once
        bullet.move();
        
        // Verify bullet moved
        assertEquals("Bullet X should have increased by 1", player.getX() + 1, bullet.getX());
        assertEquals("Bullet Y should remain the same", player.getY(), bullet.getY());
        
        // Test collision detection with a simple setup
        // Create a tank at the same position as the bullet to simulate collision
        Tank testTank = new Tank(bullet.getX(), bullet.getY());
        game.getEnemies()[0] = testTank;
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the tank's health decreased
        assertEquals("Enemy tank health should decrease by 10", 90, testTank.getHealth());
        
        // Verify that the bullet was removed
        Bullet[] updatedBullets = game.getBullets();
        assertEquals("Bullet should be removed after collision", 0, updatedBullets.length);
    }
}