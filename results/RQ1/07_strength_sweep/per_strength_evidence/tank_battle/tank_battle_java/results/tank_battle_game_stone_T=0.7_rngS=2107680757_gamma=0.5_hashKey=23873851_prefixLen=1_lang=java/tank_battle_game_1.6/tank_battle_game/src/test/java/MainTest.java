import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that enemies are properly initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        
        // Verify initial positions of player and enemies
        assertEquals("Player should start at x=100", 100, game.getPlayer().getX());
        assertEquals("Player should start at y=100", 100, game.getPlayer().getY());
        
        assertEquals("Enemy 0 should start at x=200", 200, game.getEnemies()[0].getX());
        assertEquals("Enemy 0 should start at y=200", 200, game.getEnemies()[0].getY());
        
        assertEquals("Enemy 1 should start at x=300", 300, game.getEnemies()[1].getX());
        assertEquals("Enemy 1 should start at y=300", 300, game.getEnemies()[1].getY());
        
        assertEquals("Enemy 2 should start at x=400", 400, game.getEnemies()[2].getX());
        assertEquals("Enemy 2 should start at y=400", 400, game.getEnemies()[2].getY());
    }

    /**
     * Test the core collision detection rule.
     * This verifies one small core rule.
     */
    @Test
    public void testCollisionDetectionCoreRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the player's health was reduced due to collision
        assertEquals("Player health should be reduced by 10", 90, game.getPlayer().getHealth());
        
        // Verify that the bullet was removed
        Bullet[] bullets = game.getBullets();
        assertEquals("Bullet should be removed after collision", 0, bullets.length);
    }

    /**
     * Test that the tank movement works correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assertEquals("Tank should move by SPEED units in X direction", 
                    initialX + Tank.SPEED, tank.getX());
        assertEquals("Tank Y position should remain unchanged", 
                    initialY, tank.getY());
    }

    /**
     * Test that the bullet movement works correctly.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly
        assertEquals("Bullet should move by SPEED units in X direction", 
                    initialX + Bullet.SPEED, bullet.getX());
        assertEquals("Bullet Y position should remain unchanged", 
                    initialY, bullet.getY());
    }
}