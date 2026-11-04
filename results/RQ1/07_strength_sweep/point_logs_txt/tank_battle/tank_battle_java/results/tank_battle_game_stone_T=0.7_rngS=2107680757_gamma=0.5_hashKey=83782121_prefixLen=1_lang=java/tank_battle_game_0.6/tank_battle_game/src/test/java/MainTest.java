import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        
        // Test that we can add a bullet
        Bullet bullet = game.getPlayer().fire();
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertTrue("Should have at least one bullet", game.getBullets().length > 0);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Store initial health
        int initialPlayerHealth = player.getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that player health was reduced
        assertEquals("Player health should be reduced by 10", 
                    initialPlayerHealth - 10, player.getHealth());
        
        // Verify that the bullet was removed
        assertEquals("Bullet should be removed after collision", 0, game.getBullets().length);
    }
}