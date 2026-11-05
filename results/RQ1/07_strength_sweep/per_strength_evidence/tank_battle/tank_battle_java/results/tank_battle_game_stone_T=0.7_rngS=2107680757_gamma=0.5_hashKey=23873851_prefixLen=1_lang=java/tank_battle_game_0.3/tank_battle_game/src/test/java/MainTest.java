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
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        assertEquals("Initial bullets count should be 0", 0, game.getBullets().length);
    }

    /**
     * Tests one small core rule: bullet movement and collision detection.
     * This verifies the core game logic works correctly.
     */
    @Test
    public void testBulletMovementAndSimpleCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Fire a bullet from the player
        Bullet bullet = game.getPlayer().fire();
        assertNotNull("Bullet should be fired", bullet);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify bullet was added
        Bullet[] bullets = game.getBullets();
        assertEquals("There should be 1 bullet", 1, bullets.length);
        assertSame("Added bullet should match fired bullet", bullet, bullets[0]);
        
        // Move the bullet once
        game.updateBullets();
        
        // Verify bullet moved
        assertEquals("Bullet X position should have increased", 110, bullet.getX());
        assertEquals("Bullet Y position should remain same", 100, bullet.getY());
        
        // Create a tank at the bullet's position to simulate collision
        Tank testTank = new Tank(110, 100);
        testTank.setHealth(100); // Set health for testing
        
        // Manually set up a scenario where bullet hits tank
        // We'll directly test the collision detection logic
        CollisionDetector detector = new CollisionDetector();
        
        // Since we can't easily test the full collision detection without 
        // modifying the game structure, we'll test the core collision logic
        assertTrue("Bullets at same position should collide", 
                  detector.isColliding(bullet, testTank));
        
        // Test that the collision detection works with different positions
        Tank distantTank = new Tank(200, 200);
        assertFalse("Bullets at different positions should not collide", 
                   detector.isColliding(bullet, distantTank));
    }
}