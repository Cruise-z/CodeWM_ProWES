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
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial player tank properties
        assertEquals("Player tank X position should be 100", 100, game.getPlayer().getX());
        assertEquals("Player tank Y position should be 100", 100, game.getPlayer().getY());
        assertEquals("Player tank health should be 50", 50, game.getPlayer().getHealth());
        
        // Verify initial enemy tank properties
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        assertNotNull("First enemy should not be null", game.getEnemies()[0]);
        assertEquals("First enemy X position should be 200", 200, game.getEnemies()[0].getX());
        assertEquals("First enemy Y position should be 200", 200, game.getEnemies()[0].getY());
        assertEquals("First enemy health should be 50", 50, game.getEnemies()[0].getHealth());
        
        // Verify initial map properties
        assertEquals("Map width should be 800", 800, game.getMap().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getHeight());
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
    }
    
    /**
     * Tests one small core rule: collision detection between bullet and tank.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        Bullet[] bullets = game.getBullets();
        boolean bulletRemoved = true;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assertTrue("Bullet should be removed after collision with player", bulletRemoved);
        
        // Verify that player health was reduced
        assertEquals("Player health should be reduced by 10", 40, game.getPlayer().getHealth());
    }
}