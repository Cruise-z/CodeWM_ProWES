import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game was initialized properly
        assertNotNull(game);
        
        // Verify that game entities were created
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
    }

    /**
     * Tests the core rule of bullet movement.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals(100, bullet.getX());
        assertEquals(100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position (should have moved upward by 10 units)
        assertEquals(100, bullet.getX());
        assertEquals(90, bullet.getY());
    }
}