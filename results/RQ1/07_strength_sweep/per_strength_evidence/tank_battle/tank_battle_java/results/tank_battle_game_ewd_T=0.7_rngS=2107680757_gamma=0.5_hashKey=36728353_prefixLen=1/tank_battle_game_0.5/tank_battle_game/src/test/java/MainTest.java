import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that enemies are properly initialized
        Tank[] enemies = game.getEnemies();
        assertEquals("There should be 5 enemies", 5, enemies.length);
        for (int i = 0; i < enemies.length; i++) {
            assertNotNull("Enemy " + i + " should be initialized", enemies[i]);
        }
    }

    /**
     * Test the core rule: collision detection between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create a bullet that is close to the player tank
        // Player tank is at (100, 100), so place bullet nearby
        Bullet bullet = new Bullet(110, 105);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player took damage
        assertTrue("Player should have taken damage", player.getHealth() < 100);
        
        // Verify that the bullet was removed from the game
        Bullet[] bullets = game.getBullets();
        boolean bulletRemoved = false;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletRemoved = true;
                break;
            }
        }
        assertFalse("Bullet should have been removed after collision", bulletRemoved);
    }
}