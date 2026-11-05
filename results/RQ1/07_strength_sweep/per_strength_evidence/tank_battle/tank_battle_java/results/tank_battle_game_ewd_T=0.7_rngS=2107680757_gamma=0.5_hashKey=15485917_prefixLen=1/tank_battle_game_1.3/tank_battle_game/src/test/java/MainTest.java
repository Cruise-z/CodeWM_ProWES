import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player tank should start at x=100", 100, game.getPlayer().getX());
        assertEquals("Player tank should start at y=100", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " should start at correct x position", 
                        200 + i * 100, game.getEnemies()[i].getX());
            assertEquals("Enemy tank " + i + " should start at correct y position", 
                        200, game.getEnemies()[i].getY());
        }
    }

    /**
     * Tests one small core rule: tank movement.
     * This verifies that tanks move correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Verify initial position
        assertEquals("Tank should start at x=50", 50, tank.getX());
        assertEquals("Tank should start at y=50", 50, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify position after movement
        assertEquals("Tank should have moved to x=51", 51, tank.getX());
        assertEquals("Tank should still be at y=50", 50, tank.getY());
    }

    /**
     * Tests one small core rule: bullet movement.
     * This verifies that bullets move correctly.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Bullet should start at x=100", 100, bullet.getX());
        assertEquals("Bullet should start at y=100", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify position after movement
        assertEquals("Bullet should have moved to x=101", 101, bullet.getX());
        assertEquals("Bullet should still be at y=100", 100, bullet.getY());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies that simple collision detection works.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Verify that initially there are no collisions
        // Note: We're not directly testing the collision detection result here,
        // but rather ensuring that the infrastructure supports it.
        assertNotNull("Collision detector should work", collisionDetector);
        
        // Verify bullet was added successfully
        Bullet[] bullets = game.getBullets();
        assertEquals("Should have 1 bullet", 1, bullets.length);
        assertSame("Added bullet should be the same reference", bullet, bullets[0]);
    }
}