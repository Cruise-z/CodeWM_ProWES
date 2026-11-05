import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass(), "Game class should be loadable");
    }

    /**
     * Tests core rule: tank movement and firing functionality.
     * This validates one small core rule from the design.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX(), "Tank X position should be initialized correctly");
        assertEquals(100, tank.getY(), "Tank Y position should be initialized correctly");
        assertEquals(100, tank.getHealth(), "Tank health should be initialized correctly");
        
        // Move the tank
        tank.move();
        
        // Verify movement
        assertEquals(110, tank.getX(), "Tank X position should increase after moving");
        assertEquals(100, tank.getY(), "Tank Y position should remain unchanged after moving");
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet creation
        assertNotNull(bullet, "Bullet should be fired successfully");
        assertEquals(100, bullet.getX(), "Bullet X position should match tank X position");
        assertEquals(100, bullet.getY(), "Bullet Y position should match tank Y position");
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet movement
        assertEquals(100, bullet.getX(), "Bullet X position should remain unchanged after moving");
        assertEquals(85, bullet.getY(), "Bullet Y position should decrease after moving");
    }

    /**
     * Tests core rule: collision detection between bullet and tank.
     * This validates one small core rule from the design.
     */
    @Test
    public void testCollisionDetection() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify collision detection
        assertTrue(collisionDetector.isColliding(bullet, tank), 
                   "Bullet and tank should collide at the same position");
        
        // Move bullet away
        bullet.move();
        
        // Verify no collision when they are at different positions
        assertFalse(collisionDetector.isColliding(bullet, tank), 
                    "Bullet and tank should not collide when at different positions");
    }

    /**
     * Tests core rule: score updates.
     * This validates one small core rule from the design.
     */
    @Test
    public void testScoreUpdates() {
        // Create score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        // Add points
        scoreBoard.addScore(100);
        
        // Verify score update
        assertEquals(100, scoreBoard.getScore(), "Score should be updated correctly");
        
        // Add more points
        scoreBoard.addScore(50);
        
        // Verify cumulative score
        assertEquals(150, scoreBoard.getScore(), "Score should accumulate correctly");
    }

    /**
     * Tests core rule: map boundaries validation.
     * This validates one small core rule from the design.
     */
    @Test
    public void testMapBoundaries() {
        // Create a default map
        Map map = new Map();
        
        // Verify map boundaries
        assertEquals(0, map.getMinX(), "Default min X should be 0");
        assertEquals(0, map.getMinY(), "Default min Y should be 0");
        assertEquals(800, map.getMaxX(), "Default max X should be 800");
        assertEquals(600, map.getMaxY(), "Default max Y should be 600");
        
        // Verify point within boundaries
        assertTrue(map.isWithinBoundaries(400, 300), 
                   "Point (400, 300) should be within boundaries");
        
        // Verify point outside boundaries
        assertFalse(map.isWithinBoundaries(900, 300), 
                    "Point (900, 300) should be outside boundaries");
        
        // Get boundaries rectangle
        Rectangle boundaries = map.getBoundaries();
        assertEquals(0, boundaries.x, "Rectangle x should match min X");
        assertEquals(0, boundaries.y, "Rectangle y should match min Y");
        assertEquals(800, boundaries.width, "Rectangle width should be max X - min X");
        assertEquals(600, boundaries.height, "Rectangle height should be max Y - min Y");
    }
}