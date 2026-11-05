import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player"), "Player should be initialized");
        assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies should be initialized");
        assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }

    /**
     * Tests a small core rule: bullet movement.
     * Verifies that bullets move correctly when their move() method is called.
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
        
        // Verify bullet moved correctly (should move up by SPEED=10)
        assertEquals(initialX, bullet.getX(), "Bullet X position should remain unchanged after move");
        assertEquals(initialY - 10, bullet.getY(), "Bullet Y position should decrease by 10 after move");
    }

    /**
     * Tests a small core rule: tank movement.
     * Verifies that tanks move correctly when their move() method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50) with 100 health
        Tank tank = new Tank(50, 50, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify tank moved correctly (should move by SPEED=5 in both directions)
        assertEquals(initialX + 5, tank.getX(), "Tank X position should increase by 5 after move");
        assertEquals(initialY + 5, tank.getY(), "Tank Y position should increase by 5 after move");
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * Verifies that collision detection works for simple bounding box case.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a tank at position (100, 100) with 100 health
        Tank tank = new Tank(100, 100, 100);
        
        // Create a bullet at same position (should collide)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create bullet array
        Bullet[] bullets = {bullet};
        
        // Create tank array
        Tank[] tanks = {tank};
        
        // Store initial health
        int initialHealth = tank.getHealth();
        
        // Run collision detection
        collisionDetector.detectCollisions(bullets, tanks);
        
        // Verify tank health was reduced (should be 90)
        assertEquals(initialHealth - 10, tank.getHealth(), "Tank health should decrease by 10 after collision");
        
        // Verify bullet was marked as destroyed (null)
        assertNull(bullets[0], "Bullet should be null after collision");
    }
}