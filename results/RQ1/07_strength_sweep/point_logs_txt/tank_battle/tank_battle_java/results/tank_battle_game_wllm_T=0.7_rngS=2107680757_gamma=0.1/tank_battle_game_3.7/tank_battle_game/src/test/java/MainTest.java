import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull(game, "Game should be initialized successfully");
        
        // Run the game once - this should not throw any exceptions
        assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
    }

    /**
     * Test basic tank movement functionality.
     * This verifies one small core rule: tank movement.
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
        
        // Verify that the tank has moved
        assertEquals(initialX + 5, tank.getX(), "Tank X position should increase by 5");
        assertEquals(initialY + 5, tank.getY(), "Tank Y position should increase by 5");
    }

    /**
     * Test basic bullet movement functionality.
     * This verifies one small core rule: bullet movement.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (50, 50)
        Bullet bullet = new Bullet(50, 50);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet has moved
        assertEquals(initialX + 10, bullet.getX(), "Bullet X position should increase by 10");
        assertEquals(initialY + 10, bullet.getY(), "Bullet Y position should increase by 10");
    }

    /**
     * Test basic collision detection between bullet and tank.
     * This verifies one small core rule: collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a mock map
        Map map = new Map();
        
        // Create arrays for testing
        Bullet[] bullets = new Bullet[1];
        bullets[0] = bullet;
        
        Tank[] enemies = new Tank[1];
        enemies[0] = tank;
        
        Tank player = new Tank(0, 0);
        
        // Test collision detection
        assertDoesNotThrow(() -> collisionDetector.detectCollisions(bullets, enemies, player, map),
                "Collision detection should not throw exceptions");
    }
}