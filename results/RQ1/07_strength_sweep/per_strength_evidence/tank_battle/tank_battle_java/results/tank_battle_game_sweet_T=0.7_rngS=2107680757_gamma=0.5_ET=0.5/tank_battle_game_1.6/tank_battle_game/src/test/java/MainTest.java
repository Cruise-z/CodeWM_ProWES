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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
        assertEquals("Bullets array length should be 100", 100, game.getBullets().length);
        assertEquals("Map width should be 800", 800, game.getMap().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getHeight());
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.getBullets()[0] = bullet;
        
        // Manually trigger collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player's health was reduced due to collision
        assertEquals("Player health should be reduced by 10", 90, game.getPlayer().getHealth());
        
        // Verify that the bullet was removed after collision
        assertNull("Bullet should be removed after collision", game.getBullets()[0]);
    }
}