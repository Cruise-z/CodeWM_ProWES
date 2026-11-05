import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring.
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
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        
        // Test adding a bullet
        Bullet bullet = game.getPlayer().fire();
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertTrue("There should be at least one bullet", game.getBullets().length > 0);
    }

    /**
     * Tests one small core rule: bullet movement and boundary checking.
     * This verifies the core rule functionality.
     */
    @Test
    public void testBulletMovementAndBoundaryCheck() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 100);
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Verify bullet is initially in the game
        assertEquals("Should have one bullet", 1, game.getBullets().length);
        
        // Move the bullet once
        bullet.move();
        
        // Verify bullet moved
        assertEquals("Bullet X should have increased", 101, bullet.getX());
        assertEquals("Bullet Y should remain the same", 100, bullet.getY());
        
        // Test boundary checking
        Map map = game.getMap();
        assertTrue("Bullet should be within map boundaries", 
                  map.getBoundaries().contains(bullet.getX(), bullet.getY()));
    }
}