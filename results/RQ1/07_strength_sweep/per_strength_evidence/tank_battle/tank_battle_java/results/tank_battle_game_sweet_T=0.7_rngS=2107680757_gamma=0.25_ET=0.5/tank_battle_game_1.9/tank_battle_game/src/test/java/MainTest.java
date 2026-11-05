import org.junit.Test;
import static org.junit.Assert.*;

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
        
        // Verify that all game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that the game has the expected number of enemies
        assertEquals("Should have 5 enemies", 5, game.getEnemies().length);
        
        // Verify that the game has the expected max bullets
        assertEquals("Should have 100 bullets", 100, game.getBullets().length);
    }

    /**
     * Tests one small core rule: tank movement.
     * This verifies that tanks can move within the map boundaries.
     */
    @Test
    public void testTankMovementWithinBoundaries() {
        // Create a tank at a position near the boundary
        Tank tank = new Tank(750, 550, 100); // Near the right and bottom boundaries
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved and stayed within boundaries
        assertTrue("Tank X position should increase", tank.getX() > originalX);
        assertTrue("Tank Y position should increase", tank.getY() > originalY);
        
        // Verify tank stays within map boundaries (assuming map size is 800x600)
        assertTrue("Tank X should be within map boundaries", tank.getX() >= 0);
        assertTrue("Tank Y should be within map boundaries", tank.getY() >= 0);
        assertTrue("Tank X should not exceed map width", tank.getX() <= 760); // 800 - 40 (tank width)
        assertTrue("Tank Y should not exceed map height", tank.getY() <= 560); // 600 - 40 (tank height)
    }

    /**
     * Tests bullet movement and boundary collision detection.
     * This verifies that bullets move correctly and are removed when they go out of bounds.
     */
    @Test
    public void testBulletMovementAndBoundaryCollision() {
        // Create a bullet at the bottom of the screen
        Bullet bullet = new Bullet(400, 590);
        
        // Store original position
        int originalY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved upward
        assertTrue("Bullet Y position should decrease", bullet.getY() < originalY);
        
        // Create a bullet that will go out of bounds
        Bullet outOfBoundsBullet = new Bullet(100, 10);
        int originalX = outOfBoundsBullet.getX();
        int originalY2 = outOfBoundsBullet.getY();
        
        // Move the bullet multiple times to ensure it goes out of bounds
        for (int i = 0; i < 10; i++) {
            outOfBoundsBullet.move();
        }
        
        // Verify that the bullet went out of bounds (position is set to negative values)
        // Note: This is a simplified test since our current implementation sets position to -100
        // rather than actually removing the bullet from the array
        assertTrue("Bullet should be marked as out of bounds", 
                  outOfBoundsBullet.getX() == -100 || outOfBoundsBullet.getY() == -100);
    }

    /**
     * Tests collision detection between bullet and tank.
     * This verifies that the core collision rule works correctly.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a tank
        Tank tank = new Tank(300, 300, 100);
        
        // Create a bullet that should hit the tank
        Bullet bullet = new Bullet(320, 320); // Close enough to collide
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a mock map for the test
        Map map = new Map();
        
        // Store original health
        int originalHealth = tank.getHealth();
        
        // Simulate collision detection (this would normally be called in the game loop)
        // We directly call the relevant methods to test the collision logic
        collisionDetector.checkBulletTankCollision(bullet, tank);
        
        // Verify that the tank's health was reduced
        assertEquals("Tank health should be reduced by 10", 
                    originalHealth - 10, tank.getHealth());
        
        // Verify that the bullet was marked as invalid
        assertTrue("Bullet should be marked as invalid",
                  bullet.getX() == -100 || bullet.getY() == -100);
    }
}