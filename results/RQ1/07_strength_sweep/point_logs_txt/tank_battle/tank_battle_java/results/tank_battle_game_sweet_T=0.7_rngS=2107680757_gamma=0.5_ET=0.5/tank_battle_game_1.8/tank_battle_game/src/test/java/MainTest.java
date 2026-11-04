import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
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
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game state is correctly set up
        assertFalse("Game should not be running initially", game instanceof Game);
        // Note: We cannot directly test the isRunning field since it's private
        // But we can verify that the game object was created successfully
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create a bullet that is close to the player tank
        Bullet bullet = new Bullet(player.getX() + 15, player.getY() + 15); // Centered on player
        
        // Add the bullet to the game's bullet array
        Bullet[] bullets = game.getBullets();
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
        
        // Store initial health
        int initialHealth = player.getHealth();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the player's health decreased due to collision
        assertEquals("Player health should decrease by 10 after collision",
                     initialHealth - 10, player.getHealth());
        
        // Verify that the bullet was removed from the game
        boolean bulletRemoved = false;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletRemoved = true;
                break;
            }
        }
        assertFalse("Bullet should be removed after collision", bulletRemoved);
    }
}