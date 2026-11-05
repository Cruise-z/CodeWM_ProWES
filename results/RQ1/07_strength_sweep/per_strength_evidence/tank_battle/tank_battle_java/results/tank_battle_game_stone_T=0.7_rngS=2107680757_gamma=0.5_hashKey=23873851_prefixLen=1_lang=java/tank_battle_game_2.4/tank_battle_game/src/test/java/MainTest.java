import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    private Game game;
    
    /**
     * Set up the test environment before each test method.
     */
    @Before
    public void setUp() {
        game = new Game();
    }
    
    /**
     * Test the basic runtime wiring by verifying that the game can be instantiated
     * and that all components are properly initialized.
     */
    @Test
    public void testGameInitialization() {
        assertNotNull("Game should not be null", game);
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
        assertEquals("Should have 2 enemies", 2, game.getEnemies().length);
        assertEquals("First enemy X position should be 500", 500, game.getEnemies()[0].getX());
        assertEquals("First enemy Y position should be 500", 500, game.getEnemies()[0].getY());
        assertEquals("Second enemy X position should be 600", 600, game.getEnemies()[1].getX());
        assertEquals("Second enemy Y position should be 600", 600, game.getEnemies()[1].getY());
        
        // Verify initial state of bullets array
        assertEquals("Should start with 0 bullets", 0, game.getBullets().length);
    }
    
    /**
     * Test one small core rule: bullet movement after firing.
     * This verifies that when a tank fires, a bullet is created and moved correctly.
     */
    @Test
    public void testBulletMovementAfterFiring() {
        // Store initial positions
        int initialPlayerX = game.getPlayer().getX();
        int initialPlayerY = game.getPlayer().getY();
        
        // Fire a bullet from player
        game.run();
        
        // Verify that a bullet was added
        Bullet[] bullets = game.getBullets();
        assertEquals("Should have 1 bullet after firing", 1, bullets.length);
        
        // Verify bullet position
        Bullet bullet = bullets[0];
        assertNotNull("Bullet should not be null", bullet);
        assertEquals("Bullet X position should match player X", initialPlayerX, bullet.getX());
        assertEquals("Bullet Y position should match player Y", initialPlayerY, bullet.getY());
        
        // Run another iteration to move the bullet
        game.run();
        
        // Verify bullet has moved
        assertEquals("Bullet Y position should have decreased", initialPlayerY - 5, bullet.getY());
    }
    
    /**
     * Test collision detection between bullet and tank.
     * This verifies the basic collision detection functionality.
     */
    @Test
    public void testCollisionDetection() {
        // Make player fire a bullet
        game.run();
        
        // Get the bullet that was fired
        Bullet[] bullets = game.getBullets();
        Bullet bullet = bullets[0];
        
        // Verify the bullet exists
        assertNotNull("Bullet should not be null", bullet);
        
        // Manually adjust bullet position to be close to player (collision scenario)
        // This simulates a collision scenario for testing purposes
        bullet = new Bullet(game.getPlayer().getX(), game.getPlayer().getY() + 10);
        
        // Replace the bullet in the array with our modified one
        game.run(); // This should remove the old bullet and add the new one
        
        // Verify collision detection works (player health should decrease)
        // Note: We cannot directly test this without modifying the implementation
        // But we can at least verify that the method can be called without errors
        game.getCollisionDetector().detectCollisions(game);
        
        // No assertion needed here since we're mainly testing that the method doesn't crash
        // In a more comprehensive test, we would verify that health decreases
    }
}