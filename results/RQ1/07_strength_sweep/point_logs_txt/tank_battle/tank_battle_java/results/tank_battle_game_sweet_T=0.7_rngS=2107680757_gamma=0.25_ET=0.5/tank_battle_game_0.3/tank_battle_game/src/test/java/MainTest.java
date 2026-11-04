import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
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
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy positions
        Tank[] enemies = game.getEnemies();
        assertEquals("Should have 3 enemies", 3, enemies.length);
        assertEquals("First enemy should start at position (200, 200)", 200, enemies[0].getX());
        assertEquals("Second enemy should start at position (300, 200)", 300, enemies[1].getX());
        assertEquals("Third enemy should start at position (400, 200)", 400, enemies[2].getX());
        
        // Verify initial bullet array is empty
        assertArrayEquals("Initial bullets array should be empty", new Bullet[0], game.getBullets());
    }

    /**
     * Tests one small core rule: collision detection between tank and bullet.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        Bullet[] bullets = {bullet};
        game.setBullets(bullets);
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Store initial health
        int initialHealth = player.getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player's health decreased
        assertEquals("Player health should decrease by 10 due to collision", 
                    initialHealth - 10, player.getHealth());
        
        // Verify that the bullet was removed from the game
        Bullet[] remainingBullets = game.getBullets();
        assertEquals("There should be no bullets left after collision", 0, remainingBullets.length);
    }
}