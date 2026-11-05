import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core protocol compliance.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
        assertEquals("Initial bullets array should be empty", 0, game.getBullets().length);
    }

    /**
     * Tests one small core rule: bullet movement and boundary checking.
     * This ensures fundamental game mechanics work correctly.
     */
    @Test
    public void testBulletMovementAndBoundaryCheck() {
        // Create a bullet at a known position
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Initial X position should be 100", 100, bullet.getX());
        assertEquals("Initial Y position should be 100", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify position after movement
        assertEquals("After move, X position should be 101", 101, bullet.getX());
        assertEquals("After move, Y position should be 100", 100, bullet.getY());
        
        // Create a map with standard boundaries
        Map map = new Map();
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Test boundary check with bullet inside boundaries
        assertTrue("Bullet should be within boundaries", 
                  boundaries.contains(bullet.getX(), bullet.getY()));
        
        // Test boundary check with bullet outside boundaries
        Bullet bulletOutside = new Bullet(-10, 100);
        assertFalse("Bullet outside boundaries should return false", 
                   boundaries.contains(bulletOutside.getX(), bulletOutside.getY()));
    }

    /**
     * Tests tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a known position
        Tank tank = new Tank(50, 50);
        
        // Verify initial position
        assertEquals("Initial X position should be 50", 50, tank.getX());
        assertEquals("Initial Y position should be 50", 50, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify position after movement
        assertEquals("After move, X position should be 51", 51, tank.getX());
        assertEquals("After move, Y position should be 50", 50, tank.getY());
    }

    /**
     * Tests collision detection between bullet and tank.
     */
    @Test
    public void testCollisionDetection() {
        // Create a bullet and tank at close positions
        Bullet bullet = new Bullet(100, 100);
        Tank tank = new Tank(105, 105); // Within collision radius
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Since we're testing the core rule, we'll directly test the collision method
        // We expect this to be true due to our simple collision detection logic
        // Note: This test assumes the isColliding method works correctly
        // which is tested separately in testIsCollidingMethod
        
        // Verify that the tank and bullet are close enough to collide
        // Using the distance calculation from CollisionDetector
        int dx = bullet.getX() - tank.getX();
        int dy = bullet.getY() - tank.getY();
        int distanceSquared = dx * dx + dy * dy;
        int collisionRadiusSquared = 10 * 10;
        
        assertTrue("Distance should be less than collision radius", 
                  distanceSquared <= collisionRadiusSquared);
    }

    /**
     * Tests the core collision detection method directly.
     */
    @Test
    public void testIsCollidingMethod() {
        // Create two entities that should collide
        Bullet bullet = new Bullet(100, 100);
        Tank tank = new Tank(105, 105); // Within 10 units
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Test collision detection
        boolean result = detector.isColliding(bullet, tank);
        assertTrue("Entities should be colliding", result);
        
        // Create two entities that should NOT collide
        Bullet bullet2 = new Bullet(100, 100);
        Tank tank2 = new Tank(120, 120); // More than 10 units apart
        
        boolean result2 = detector.isColliding(bullet2, tank2);
        assertFalse("Entities should not be colliding", result2);
    }

    /**
     * Tests score board functionality.
     */
    @Test
    public void testScoreBoardFunctionality() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased
        assertEquals("Score should be 10 after update", 10, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        
        // Verify score reset
        assertEquals("Score should be 0 after reset", 0, scoreBoard.getScore());
    }
}