import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state of player tank
        assertEquals("Player tank X position should be 100", 100, game.getPlayer().getX());
        assertEquals("Player tank Y position should be 100", 100, game.getPlayer().getY());
        assertEquals("Player tank health should be 100", 100, game.getPlayer().getHealth());
        
        // Verify initial state of enemies
        assertEquals("Should have 3 enemies", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy " + i + " X position should be correct", 200 + i * 100, game.getEnemies()[i].getX());
            assertEquals("Enemy " + i + " Y position should be correct", 200, game.getEnemies()[i].getY());
            assertEquals("Enemy " + i + " health should be 100", 100, game.getEnemies()[i].getHealth());
        }
        
        // Verify initial state of map
        assertEquals("Map width should be 800", 800, game.getMap().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getHeight());
        
        // Verify initial state of score board
        assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the player tank and move it to a known position
        Tank player = game.getPlayer();
        player.setX(100);
        player.setY(100);
        
        // Create a bullet at a position that should collide with the player
        Bullet bullet = new Bullet(110, 110); // Within 20 units distance
        
        // Add the bullet to the game's bullet array
        game.getBullets()[0] = bullet;
        
        // Manually call collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed (collision occurred)
        assertNull("Bullet should be removed after collision", game.getBullets()[0]);
        
        // Verify that player health decreased
        assertEquals("Player health should decrease by 10", 90, player.getHealth());
        
        // Test another scenario: bullet that doesn't hit anything
        // Reset the bullet
        game.getBullets()[0] = new Bullet(500, 500); // Far away from player
        Bullet testBullet = game.getBullets()[0];
        
        // Call collision detection again
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet wasn't removed (no collision)
        assertNotNull("Bullet should remain if no collision", game.getBullets()[0]);
        
        // Test enemy collision
        Tank enemy = game.getEnemies()[0];
        enemy.setX(200);
        enemy.setY(200);
        
        // Create a bullet that hits the enemy
        Bullet enemyBullet = new Bullet(210, 210);
        game.getBullets()[1] = enemyBullet;
        
        // Call collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed
        assertNull("Enemy bullet should be removed after collision", game.getBullets()[1]);
        
        // Verify that enemy health decreased
        assertEquals("Enemy health should decrease by 10", 90, enemy.getHealth());
    }
}