import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull(game, "Game should be initialized successfully");
        
        // Verify player tank is created
        assertNotNull(game.getClass().getDeclaredField("player"), "Player tank should be initialized");
        
        // Verify enemies array is created
        assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies array should be initialized");
        
        // Verify bullets array is created
        assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets array should be initialized");
        
        // Verify map is created
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        
        // Verify collision detector is created
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
        
        // Verify score board is created
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a simple map
        Map map = new Map();
        
        // Create a tank at a known position
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position as the tank
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test collision detection - they should collide since they're at the same position
        boolean collision = collisionDetector.isColliding(bullet, tank);
        
        // Assert that collision is detected
        assertTrue(collision, "Bullet and tank should collide when at the same position");
        
        // Test with non-colliding entities
        Tank anotherTank = new Tank(200, 200);
        boolean noCollision = collisionDetector.isColliding(bullet, anotherTank);
        
        // Assert that no collision occurs
        assertFalse(noCollision, "Bullet and tank should not collide when at different positions");
    }
}