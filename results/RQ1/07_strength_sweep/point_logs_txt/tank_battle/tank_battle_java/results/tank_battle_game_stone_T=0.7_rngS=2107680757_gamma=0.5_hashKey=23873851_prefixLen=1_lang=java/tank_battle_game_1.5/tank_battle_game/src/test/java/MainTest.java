import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all components are properly linked and the game can start.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that enemies are properly created
        assertEquals("Should have 3 enemies", 3, game.getEnemies().length);
        
        // Verify initial positions
        assertEquals("Player should start at (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy positions
        assertEquals("Enemy 0 should start at (200, 200)", 200, game.getEnemies()[0].getX());
        assertEquals("Enemy 0 should start at (200, 200)", 200, game.getEnemies()[0].getY());
        assertEquals("Enemy 1 should start at (300, 200)", 300, game.getEnemies()[1].getX());
        assertEquals("Enemy 1 should start at (300, 200)", 200, game.getEnemies()[1].getY());
        assertEquals("Enemy 2 should start at (400, 200)", 400, game.getEnemies()[2].getX());
        assertEquals("Enemy 2 should start at (400, 200)", 200, game.getEnemies()[2].getY());
    }

    /**
     * Test one small core rule: bullet movement and collision detection.
     * This validates that bullets move correctly and can be detected for collisions.
     */
    @Test
    public void testBulletMovementAndCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at a known position
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial bullet position
        assertEquals("Bullet should start at (100, 100)", 100, bullet.getX());
        assertEquals("Bullet should start at (100, 100)", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet has moved up (since speed is 10 and y-axis increases downward)
        assertEquals("Bullet should move up by 10 units", 90, bullet.getY());
        
        // Test collision detection with a tank at the same position
        Tank tank = new Tank(100, 100);
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify collision detection works
        boolean collision = collisionDetector.isColliding(bullet, tank);
        assertTrue("Bullet and tank should collide", collision);
        
        // Test with a tank that is too far away
        Tank distantTank = new Tank(200, 200);
        boolean noCollision = collisionDetector.isColliding(bullet, distantTank);
        assertFalse("Bullet and distant tank should not collide", noCollision);
    }
}