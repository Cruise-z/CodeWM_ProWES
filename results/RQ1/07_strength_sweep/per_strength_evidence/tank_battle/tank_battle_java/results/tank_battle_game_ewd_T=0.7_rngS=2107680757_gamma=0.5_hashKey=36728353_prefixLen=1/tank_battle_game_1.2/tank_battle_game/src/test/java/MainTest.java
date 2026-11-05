import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     */
    @Test
    public void testGameInstantiationAndBasicRun() {
        // Create a game instance - this tests the basic wiring
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Test that the game can be run without throwing exceptions
        // (This is a basic smoke test - actual game loop logic is tested elsewhere)
        try {
            game.run();
        } catch (Exception e) {
            fail("Game.run() should not throw exception: " + e.getMessage());
        }
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create a bullet that should collide with the player tank
        // Position the bullet close to the player tank
        Bullet bullet = new Bullet(player.getX() + 5, player.getY() + 5);
        
        // Manually add the bullet to the game's bullet array
        Bullet[] bullets = game.getBullets();
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
        
        // Store original health
        int originalHealth = player.getHealth();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the player's health decreased
        assertEquals("Player health should decrease by 10 after collision",
                originalHealth - 10, player.getHealth());
        
        // Verify that the bullet was removed from the array
        boolean bulletRemoved = true;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assertTrue("Bullet should be removed after collision", bulletRemoved);
    }
}