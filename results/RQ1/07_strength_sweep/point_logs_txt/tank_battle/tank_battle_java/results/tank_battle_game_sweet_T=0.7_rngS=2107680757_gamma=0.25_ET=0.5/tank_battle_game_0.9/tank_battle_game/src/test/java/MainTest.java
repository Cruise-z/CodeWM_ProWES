import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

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
    public void testGameInitialization() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that the game has the expected number of enemies
        assertEquals("Should have 5 enemies", 5, game.getEnemies().length);
        
        // Verify that the game has the expected number of bullets
        assertEquals("Should have 100 bullets", 100, game.getBullets().length);
    }

    /**
     * Tests one small core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Initial x position should be 100", 100, bullet.getX());
        assertEquals("Initial y position should be 100", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position
        assertEquals("After moving, x position should be 105", 105, bullet.getX());
        assertEquals("After moving, y position should be 100", 100, bullet.getY());
    }

    /**
     * Tests one small core rule: tank movement.
     * Verifies that tanks move correctly when moved.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals("Initial x position should be 100", 100, tank.getX());
        assertEquals("Initial y position should be 100", 100, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify updated position
        assertEquals("After moving, x position should be 110", 110, tank.getX());
        assertEquals("After moving, y position should be 100", 100, tank.getY());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * Verifies that collision detection works for simple cases.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create a bullet that should collide with the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Manually trigger collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        boolean bulletExists = false;
        for (Bullet b : game.getBullets()) {
            if (b == bullet) {
                bulletExists = true;
                break;
            }
        }
        assertTrue("Bullet should be removed after collision", !bulletExists);
        
        // Verify that player health decreased
        assertEquals("Player health should decrease by 10", 90, player.getHealth());
    }
}