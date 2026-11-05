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
    public void testGameInitializationAndRun() {
        // Create and run the game - this should not throw any exceptions
        Game game = new Game();
        game.run();
        
        // Verify that game components were initialized correctly
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("There should be 2 enemies", 2, game.getEnemies().length);
        assertEquals("Initial bullets array should be empty", 0, game.getBullets().length);
    }

    /**
     * Tests the core rule: bullet movement after firing.
     * This verifies one small core rule.
     */
    @Test
    public void testBulletMovementAfterFiring() {
        // Create a game instance
        Game game = new Game();
        
        // Fire a bullet from the player
        Bullet playerBullet = game.getPlayer().fire();
        
        // Verify bullet was created
        assertNotNull("Bullet should be created when firing", playerBullet);
        
        // Store initial position
        int initialX = playerBullet.getX();
        int initialY = playerBullet.getY();
        
        // Move the bullet
        playerBullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet X position should have increased by 10", 
                    initialX + 10, playerBullet.getX());
        assertEquals("Bullet Y position should remain the same", 
                    initialY, playerBullet.getY());
    }
}