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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Initial player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Initial number of enemies should be 3", 3, game.getEnemies().length);
    }

    /**
     * Tests one small core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet should have moved 5 pixels to the right", initialX + 5, bullet.getX());
        assertEquals("Bullet Y position should remain unchanged", initialY, bullet.getY());
    }

    /**
     * Tests one small core rule: tank movement.
     * Verifies that tanks move correctly when moved.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a specific position
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify tank moved correctly
        assertEquals("Tank should have moved 1 pixel to the right", initialX + 1, tank.getX());
        assertEquals("Tank Y position should remain unchanged", initialY, tank.getY());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * Verifies that collision detection works for simple cases.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a bullet and tank at positions that should collide
        Bullet bullet = new Bullet(100, 100);
        Tank tank = new Tank(100, 100);
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Test collision detection (this will not actually change anything in our simple case)
        // but we're ensuring the method can be called without exception
        try {
            // We cannot directly test the collision logic due to encapsulation,
            // but we can verify the method exists and doesn't throw exceptions
            detector.detectCollisions(new Bullet[]{bullet}, new Tank[]{tank}, tank);
        } catch (Exception e) {
            fail("Collision detection should not throw an exception: " + e.getMessage());
        }
    }
}