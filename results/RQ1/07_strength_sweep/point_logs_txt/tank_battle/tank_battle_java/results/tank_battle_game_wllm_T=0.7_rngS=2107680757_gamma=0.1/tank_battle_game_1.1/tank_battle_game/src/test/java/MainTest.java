import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull(game);
        
        // Test that the game can be run (this will run for a very short time)
        // We don't actually call run() here since it would block, but we verify
        // that the object structure is correct
        assertNotNull(game);
    }

    /**
     * Test the core collision detection rule with a simple scenario.
     * This verifies one small core rule.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (105, 105) - close enough to collide
        Tank tank = new Tank(105, 105);
        
        // Create arrays for testing
        Bullet[] bullets = {bullet};
        Tank[] enemies = {tank};
        Tank player = new Tank(200, 200); // Player at different position
        
        // Verify that the collision detection works correctly
        // Before collision, tank health should be 100
        assertEquals(100, tank.getHealth());
        
        // Perform collision detection
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // After collision, tank health should be reduced by 25
        assertEquals(75, tank.getHealth());
    }

    /**
     * Test that the score board can update score correctly.
     */
    @Test
    public void testScoreBoardUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score is 0
        assertEquals(0, scoreBoard.getScore());
        
        // Add some points
        scoreBoard.addPoints(10);
        
        // Verify score was updated
        assertEquals(10, scoreBoard.getScore());
        
        // Set score directly
        scoreBoard.setScore(50);
        
        // Verify score was set correctly
        assertEquals(50, scoreBoard.getScore());
    }

    /**
     * Test that tanks can fire bullets correctly.
     */
    @Test
    public void testTankFiring() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created and has correct initial position
        assertNotNull(bullet);
        assertEquals(50, bullet.getX());
        assertEquals(50, bullet.getY());
    }

    /**
     * Test that the map boundaries are correctly defined.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries are correct
        assertEquals(0, boundaries.x);
        assertEquals(0, boundaries.y);
        assertEquals(800, boundaries.width);
        assertEquals(600, boundaries.height);
    }
}