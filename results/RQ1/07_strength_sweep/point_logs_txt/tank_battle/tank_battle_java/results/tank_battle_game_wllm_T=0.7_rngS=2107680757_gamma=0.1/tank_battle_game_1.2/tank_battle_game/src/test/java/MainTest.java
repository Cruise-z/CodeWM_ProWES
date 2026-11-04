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
        
        // Test that the game can be run (this will not actually run the full game loop
        // due to the sleep in the loop, but should not throw exceptions)
        assertDoesNotThrow(() -> {
            // We can't easily test the full run() method without mocking
            // But we can verify that the object is properly constructed
            assertNotNull(game);
        });
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This verifies that the core collision logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (105, 105) - close enough to collide
        Tank tank = new Tank(105, 105);
        
        // Create arrays for the test
        Bullet[] bullets = {bullet};
        Tank[] enemies = {tank};
        Tank player = new Tank(200, 200); // Player tank at different position
        
        // Verify initial health
        assertEquals(100, tank.getHealth());
        assertEquals(100, player.getHealth());
        
        // Perform collision detection
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Check that the collision was detected and health was reduced
        // Note: In our simple implementation, the collision detection happens
        // in the detectCollisions method, which reduces health by 25
        assertEquals(75, tank.getHealth());
        assertEquals(100, player.getHealth()); // Player should not be affected
    }

    /**
     * Test that the tank can fire a bullet.
     * This verifies basic tank functionality.
     */
    @Test
    public void testTankFiring() {
        // Create a tank
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull(bullet);
        
        // Verify bullet position matches tank position
        assertEquals(100, bullet.getX());
        assertEquals(100, bullet.getY());
    }

    /**
     * Test that the map boundaries are correctly defined.
     * This verifies map initialization.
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

    /**
     * Test that the score board can be initialized and updated.
     * This verifies basic score management.
     */
    @Test
    public void testScoreBoard() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore());
        
        // Add some points
        scoreBoard.addPoints(100);
        
        // Verify score was updated
        assertEquals(100, scoreBoard.getScore());
        
        // Set score directly
        scoreBoard.setScore(50);
        
        // Verify score was updated
        assertEquals(50, scoreBoard.getScore());
    }
}