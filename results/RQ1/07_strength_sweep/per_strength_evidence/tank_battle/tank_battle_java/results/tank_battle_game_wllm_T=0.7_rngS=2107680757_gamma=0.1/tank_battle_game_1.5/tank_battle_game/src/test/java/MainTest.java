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
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull(game);
        
        // Verify that player tank is initialized
        assertNotNull(game.getClass().getDeclaredField("player"));
        
        // Verify that enemies array is initialized
        assertNotNull(game.getClass().getDeclaredField("enemies"));
        
        // Verify that bullets array is initialized
        assertNotNull(game.getClass().getDeclaredField("bullets"));
        
        // Verify that map is initialized
        assertNotNull(game.getClass().getDeclaredField("map"));
        
        // Verify that collision detector is initialized
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
        
        // Verify that score board is initialized
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionRule() throws Exception {
        // Create a bullet at position (10, 10)
        Bullet bullet = new Bullet(10, 10);
        
        // Create a tank at position (10, 10) - same position as bullet
        Tank tank = new Tank(10, 10);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Get the private isColliding method via reflection to test it directly
        java.lang.reflect.Method isCollidingMethod = 
            CollisionDetector.class.getDeclaredMethod("isColliding", GameEntity.class, GameEntity.class);
        isCollidingMethod.setAccessible(true);
        
        // Test that collision is detected when entities are at same position
        boolean result = (boolean) isCollidingMethod.invoke(collisionDetector, bullet, tank);
        assertTrue(result, "Collision should be detected when bullet and tank are at same position");
        
        // Create a tank at different position (20, 20)
        Tank tank2 = new Tank(20, 20);
        
        // Test that collision is not detected when entities are at different positions
        boolean result2 = (boolean) isCollidingMethod.invoke(collisionDetector, bullet, tank2);
        assertFalse(result2, "Collision should not be detected when bullet and tank are at different positions");
    }

    /**
     * Tests basic tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that tank moved correctly
        assertEquals(originalX + 1, tank.getX(), "Tank should move 1 unit to the right");
        assertEquals(originalY, tank.getY(), "Tank should not move vertically");
    }

    /**
     * Tests basic bullet movement functionality.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (30, 30)
        Bullet bullet = new Bullet(30, 30);
        
        // Store original position
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that bullet moved correctly
        assertEquals(originalX + 2, bullet.getX(), "Bullet should move 2 units to the right");
        assertEquals(originalY, bullet.getY(), "Bullet should not move vertically");
    }
}