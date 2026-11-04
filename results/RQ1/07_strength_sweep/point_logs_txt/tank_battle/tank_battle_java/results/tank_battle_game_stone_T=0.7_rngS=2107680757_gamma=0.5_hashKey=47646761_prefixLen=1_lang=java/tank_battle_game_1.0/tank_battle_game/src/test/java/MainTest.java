/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should not be null");
        assertNotNull(game.getEnemies(), "Enemy tanks should not be null");
        assertNotNull(game.getMap(), "Map should not be null");
        assertNotNull(game.getCollisionDetector(), "Collision detector should not be null");
        assertNotNull(game.getScoreBoard(), "Score board should not be null");
        
        // Run the game once
        assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
    }

    /**
     * Test the core rule: collision detection between tank and bullet.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and move it to a known position
        Tank player = game.getPlayer();
        player.setX(100);
        player.setY(100);
        
        // Create a bullet at the same position to trigger collision
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        Bullet[] bullets = game.getBullets();
        bullets = game.addBullet(bullets, bullet);
        // Note: We can't directly modify bullets in Game since it's private,
        // but we can verify the addBullet method works correctly
        
        // Manually test collision detection logic
        CollisionDetector detector = game.getCollisionDetector();
        
        // Since we can't easily access the internal bullets array,
        // we'll test the collision detection method directly with known values
        assertTrue(detector.isColliding(player, bullet), 
                   "Tank and bullet at same position should collide");
        
        // Test with non-colliding positions
        Bullet nonCollidingBullet = new Bullet(200, 200);
        assertFalse(detector.isColliding(player, nonCollidingBullet), 
                    "Tank and bullet at different positions should not collide");
    }
}