import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated successfully", game);
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game can run without throwing exceptions
        // This tests the basic flow of the game loop
        try {
            game.run();
        } catch (Exception e) {
            fail("Game.run() should not throw exceptions: " + e.getMessage());
        }
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This validates the collision detection functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for collision testing
        Game game = new Game();
        
        // Get the player tank and move it to a known position
        Tank player = game.getPlayer();
        player.setHealth(100); // Reset health
        
        // Create a bullet at the same position as the player
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player's health was reduced
        assertEquals("Player health should be reduced by 10 after collision", 
                    90, player.getHealth());
        
        // Verify that the bullet was removed
        Bullet[] bullets = game.getBullets();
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