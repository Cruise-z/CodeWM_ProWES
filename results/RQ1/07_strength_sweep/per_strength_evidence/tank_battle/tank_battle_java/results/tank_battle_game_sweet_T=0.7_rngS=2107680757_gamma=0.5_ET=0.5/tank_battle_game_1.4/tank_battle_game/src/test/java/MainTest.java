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
     * Tests one small core rule: bullet movement and collision detection.
     * This validates the interaction between bullet movement and collision detection.
     */
    @Test
    public void testBulletMovementAndSimpleCollision() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        
        // Verify bullet was created correctly
        assertNotNull("Bullet should not be null after firing", bullet);
        assertEquals("Bullet X position should match player X", player.getX(), bullet.getX());
        assertEquals("Bullet Y position should match player Y", player.getY(), bullet.getY());
        
        // Move the bullet once
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet X position should have increased by 1", player.getX() + 1, bullet.getX());
        assertEquals("Bullet Y position should remain the same", player.getY(), bullet.getY());
        
        // Add bullet to game's bullet array manually for testing
        Bullet[] bullets = game.getBullets();
        boolean added = false;
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                added = true;
                break;
            }
        }
        assertTrue("Bullet should be added to bullets array", added);
        
        // Move the game once to trigger collision detection
        // We'll directly call the collision detection since we're testing a small rule
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify bullet still exists (no collision in this simple test)
        boolean bulletExists = false;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletExists = true;
                break;
            }
        }
        assertTrue("Bullet should still exist after collision detection", bulletExists);
        
        // Verify score was updated
        game.getScoreBoard().updateScore();
        assertEquals("Score should be incremented", 1, game.getScoreBoard().getScore());
    }
}