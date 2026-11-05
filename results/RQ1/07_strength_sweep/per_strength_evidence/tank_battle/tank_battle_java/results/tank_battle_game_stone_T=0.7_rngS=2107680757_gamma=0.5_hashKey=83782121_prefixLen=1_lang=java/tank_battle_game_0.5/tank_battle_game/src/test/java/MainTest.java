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
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at x=100", 100, game.getPlayer().getX());
        assertEquals("Player should start at y=100", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " should start at correct x position", 
                        200 + i * 100, game.getEnemies()[i].getX());
            assertEquals("Enemy tank " + i + " should start at y=200", 200, game.getEnemies()[i].getY());
        }
    }

    /**
     * Tests the core rule of bullet firing and movement.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletFiringAndMovement() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        
        // Verify bullet was created
        assertNotNull("Bullet should not be null after firing", bullet);
        
        // Verify bullet starts at the same position as the tank
        assertEquals("Bullet should start at tank's x position", player.getX(), bullet.getX());
        assertEquals("Bullet should start at tank's y position", player.getY(), bullet.getY());
        
        // Move the bullet once
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet should have moved right by 1", player.getX() + 1, bullet.getX());
        assertEquals("Bullet y position should remain unchanged", player.getY(), bullet.getY());
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Verify bullet is now in the game
        Bullet[] bullets = game.getBullets();
        assertEquals("Should have 1 bullet in the game", 1, bullets.length);
        assertSame("Added bullet should be the same instance", bullet, bullets[0]);
    }
}