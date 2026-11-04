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
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated", game);
        
        // Test that run method doesn't throw exceptions
        // This verifies basic runtime wiring
        game.run();
    }

    /**
     * Tests core rule: bullet movement.
     * Verifies that bullets move upward when their move() method is called.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved upward (y coordinate decreased)
        assertEquals("Bullet should have moved upward", initialY - Bullet.SPEED, bullet.getY());
        assertEquals("Bullet X position should remain unchanged", 100, bullet.getX());
    }

    /**
     * Tests core rule: tank movement.
     * Verifies that tanks move upward when their move() method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify tank moved upward (y coordinate decreased)
        assertEquals("Tank should have moved upward", initialY - Tank.SPEED, tank.getY());
        assertEquals("Tank X position should remain unchanged", 100, tank.getX());
    }

    /**
     * Tests core rule: tank firing.
     * Verifies that tanks can fire bullets and return them correctly.
     */
    @Test
    public void testTankFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Fire bullets
        Bullet[] bullets = tank.fire();
        
        // Verify that a bullet was fired
        assertNotNull("Should return an array of bullets", bullets);
        assertEquals("Should fire exactly one bullet", 1, bullets.length);
        
        // Verify bullet properties
        Bullet bullet = bullets[0];
        assertNotNull("Bullet should not be null", bullet);
        assertEquals("Bullet X position should be at center of tank", 100 + Tank.WIDTH / 2, bullet.getX());
        assertEquals("Bullet Y position should be at top of tank", 100, bullet.getY());
    }
}