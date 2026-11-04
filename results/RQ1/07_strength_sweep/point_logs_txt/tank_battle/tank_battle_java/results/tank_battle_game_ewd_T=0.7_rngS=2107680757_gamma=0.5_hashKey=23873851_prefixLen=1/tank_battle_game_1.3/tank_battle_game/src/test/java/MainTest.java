import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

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
    public void testGameInitializationAndRun() {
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
        assertEquals("Initial bullets count should be 0", 0, game.getBullets().length);
    }

    /**
     * Tests the core rule of bullet firing and movement.
     * This verifies one small core rule.
     */
    @Test
    public void testBulletFiringAndMovement() {
        // Create a new game instance
        Game game = new Game();
        
        // Fire a bullet from the player
        Bullet bullet = game.getPlayer().fire();
        
        // Verify bullet is created
        assertNotNull("Bullet should be created when firing", bullet);
        
        // Verify bullet initial position
        assertEquals("Bullet X position should match tank center", 
                    game.getPlayer().getX() + Tank.getWidth() / 2, bullet.getX());
        assertEquals("Bullet Y position should match tank center", 
                    game.getPlayer().getY() + Tank.getHeight() / 2, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet Y position should decrease after moving up", 
                    bullet.getY() + Bullet.SPEED, bullet.getY());
    }
}