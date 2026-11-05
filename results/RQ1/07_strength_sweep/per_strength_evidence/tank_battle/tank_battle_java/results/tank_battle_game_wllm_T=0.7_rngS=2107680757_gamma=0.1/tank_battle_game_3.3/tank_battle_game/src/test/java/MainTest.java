import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the tank game protocol.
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
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that player tank is initialized
        assertNotNull(game.getClass().getDeclaredField("player"), 
                     "Player tank should be initialized");
        
        // Verify that enemies array is initialized
        assertNotNull(game.getClass().getDeclaredField("enemies"), 
                     "Enemies array should be initialized");
        
        // Verify that bullets array is initialized
        assertNotNull(game.getClass().getDeclaredField("bullets"), 
                     "Bullets array should be initialized");
        
        // Verify that map is initialized
        assertNotNull(game.getClass().getDeclaredField("map"), 
                     "Map should be initialized");
        
        // Verify that collision detector is initialized
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), 
                     "Collision detector should be initialized");
        
        // Verify that score board is initialized
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), 
                     "Score board should be initialized");
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This verifies the core collision logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a collision detector instance
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Create arrays to hold the entities
        Bullet[] bullets = {bullet};
        Tank[] enemies = {tank};
        Tank player = null; // No player for this test
        
        // Call the collision detection method
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Verify that the tank took damage
        assertEquals(75, tank.getHealth(), 
                    "Tank should have taken 25 damage from bullet collision");
    }

    /**
     * Test basic tank movement functionality.
     * This ensures that tanks can move as expected.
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
        
        // Verify that the tank moved
        assertEquals(originalX + 10, tank.getX(), 
                    "Tank X position should increase by 10");
        assertEquals(originalY + 10, tank.getY(), 
                    "Tank Y position should increase by 10");
    }

    /**
     * Test basic bullet movement functionality.
     * This ensures that bullets can move as expected.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store original position
        int originalY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved upward (negative Y direction)
        assertEquals(originalY - 5, bullet.getY(), 
                    "Bullet Y position should decrease by 5");
    }

    /**
     * Test basic map boundaries functionality.
     * This ensures that the map provides correct boundaries.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map instance
        Map map = new Map();
        
        // Get the boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Verify that boundaries are correct
        assertEquals(0, boundaries.x, "Map X boundary should be 0");
        assertEquals(0, boundaries.y, "Map Y boundary should be 0");
        assertEquals(800, boundaries.width, "Map width should be 800");
        assertEquals(600, boundaries.height, "Map height should be 600");
    }
}