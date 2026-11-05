import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Verify that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that we can call run method without exception
        assertDoesNotThrow(() -> game.run(), "Game run method should not throw exception");
    }

    /**
     * Tests core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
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
        
        // Verify bullet moved up by 10 units (as per implementation)
        assertEquals(initialX, bullet.getX(), "Bullet X position should remain unchanged after move");
        assertEquals(initialY - 10, bullet.getY(), "Bullet Y position should decrease by 10 after move");
    }

    /**
     * Tests core rule: tank movement.
     * Verifies that tanks move correctly when moved.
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
        
        // Verify tank moved right by 10 units (as per implementation)
        assertEquals(initialX + 10, tank.getX(), "Tank X position should increase by 10 after move");
        assertEquals(initialY, tank.getY(), "Tank Y position should remain unchanged after move");
    }

    /**
     * Tests core rule: tank firing.
     * Verifies that tanks can fire bullets.
     */
    @Test
    public void testTankFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull(bullet, "Fired bullet should not be null");
        
        // Verify bullet starts at tank's position
        assertEquals(tank.getX(), bullet.getX(), "Bullet X position should match tank's X position");
        assertEquals(tank.getY(), bullet.getY(), "Bullet Y position should match tank's Y position");
    }

    /**
     * Tests core rule: collision detection between bullet and tank.
     * Verifies simple distance-based collision detection works.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a player tank and an enemy tank at known positions
        Tank player = new Tank(100, 100);
        Tank enemy = new Tank(115, 100); // Within 20 pixel range
        
        // Create a bullet at player position
        Bullet bullet = player.fire();
        
        // Create a map for boundary checking
        Map map = new Map();
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create bullet array with our bullet
        Bullet[] bullets = {bullet};
        Tank[] enemies = {enemy};
        
        // Run collision detection
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // Verify bullet was marked as destroyed (set to null)
        assertNull(bullets[0], "Bullet should be destroyed after hitting enemy");
    }
}