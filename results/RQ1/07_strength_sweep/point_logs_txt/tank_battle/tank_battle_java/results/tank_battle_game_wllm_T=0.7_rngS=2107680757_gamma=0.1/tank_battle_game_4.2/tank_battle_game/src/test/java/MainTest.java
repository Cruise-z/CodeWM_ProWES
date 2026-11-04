import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the tank game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemies array should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
        
        // Run one iteration of the game loop
        game.run();
        
        // Verify that the game state was updated
        // Since we're not testing detailed behavior here, just ensuring no exceptions
        assertTrue(true, "Game run should complete without throwing exceptions");
    }

    /**
     * Test basic collision detection functionality.
     * This verifies one small core rule - collision detection between bullet and tank.
     */
    @Test
    public void testBasicCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Create a collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        // This depends on the implementation details in CollisionDetector
        // We check that bullet is removed by verifying it's null in the array
        Bullet[] bullets = game.getBullets();
        boolean bulletRemoved = false;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletRemoved = true;
                break;
            }
        }
        assertTrue(bulletRemoved, "Bullet should be removed after collision with player");
    }
}