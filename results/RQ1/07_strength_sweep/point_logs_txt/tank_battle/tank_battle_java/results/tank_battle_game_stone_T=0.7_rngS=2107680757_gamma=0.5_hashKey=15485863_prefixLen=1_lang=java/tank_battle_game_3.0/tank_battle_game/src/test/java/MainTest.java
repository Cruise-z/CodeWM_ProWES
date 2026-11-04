import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol test for the Tank Game application.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
    }

    /**
     * Tests the core rule of bullet movement and collision detection.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletMovementAndSimpleCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial player tank position
        Tank player = game.getPlayer();
        int initialPlayerX = player.getX();
        
        // Fire a bullet from player
        Bullet playerBullet = player.fire();
        assertNotNull("Player should be able to fire a bullet", playerBullet);
        
        // Add bullet to game
        game.addBulletForTesting(playerBullet);
        
        // Move bullets once to ensure they move
        game.updateBulletsForTesting();
        
        // Verify bullet moved
        assertTrue("Bullet should have moved to the right", playerBullet.getX() > initialPlayerX);
        
        // Create a simple tank at the same position as the bullet to test collision
        Tank testTank = new Tank(playerBullet.getX(), playerBullet.getY());
        
        // Verify collision detection works
        CollisionDetector detector = new CollisionDetector();
        
        // Mock the game to return our test tank
        // We'll directly test the collision method since we know the exact positions
        boolean collision = detector.checkCollision(playerBullet, testTank);
        assertTrue("Bullet should collide with tank at same position", collision);
    }
}