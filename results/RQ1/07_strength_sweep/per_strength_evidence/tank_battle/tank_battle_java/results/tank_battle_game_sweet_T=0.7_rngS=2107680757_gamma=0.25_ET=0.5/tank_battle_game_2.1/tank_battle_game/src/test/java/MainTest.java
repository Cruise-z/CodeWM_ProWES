import static org.junit.Assert.*;
import org.junit.Test;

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
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game has the correct number of enemies
        assertEquals("Should have 5 enemies", 5, game.getEnemies().length);
        
        // Verify that the game has the correct max bullet count
        assertEquals("Should have 100 bullets", 100, game.getBullets().length);
    }

    /**
     * Tests core collision detection rule: bullet-tank collision.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a test scenario with a bullet and a tank
        Tank tank = new Tank(100, 100, 30);
        Bullet bullet = new Bullet(115, 115); // Bullet positioned to collide with tank
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a mock map for the test
        Map map = new Map();
        
        // Create arrays to hold our test entities
        Tank[] enemies = {tank};
        Bullet[] bullets = {bullet};
        
        // Store original health values
        int originalTankHealth = tank.getHealth();
        
        // Execute collision detection
        collisionDetector.detectCollisions(null, enemies, bullets, map);
        
        // Verify that the tank health was reduced due to collision
        assertEquals("Tank health should be reduced by 10", 
                    originalTankHealth - 10, tank.getHealth());
        
        // Verify that the bullet was marked as invalid (moved off-screen)
        assertEquals("Bullet should be moved off-screen", -100, bullet.getY());
    }

    /**
     * Tests core collision detection rule: tank boundary collision.
     * This verifies another small core rule implementation.
     */
    @Test
    public void testTankBoundaryCollisionDetection() {
        // Create a tank positioned at the edge of the map
        Tank tank = new Tank(-10, 100, 30); // X position is outside left boundary
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a mock map for the test
        Map map = new Map();
        
        // Create arrays to hold our test entities
        Tank[] enemies = {tank};
        Bullet[] bullets = {};
        
        // Store original position
        int originalX = tank.getX();
        
        // Execute collision detection
        collisionDetector.detectCollisions(null, enemies, bullets, map);
        
        // Verify that the tank was moved back within boundaries
        assertEquals("Tank should be moved to the left boundary", 0, tank.getX());
    }
}