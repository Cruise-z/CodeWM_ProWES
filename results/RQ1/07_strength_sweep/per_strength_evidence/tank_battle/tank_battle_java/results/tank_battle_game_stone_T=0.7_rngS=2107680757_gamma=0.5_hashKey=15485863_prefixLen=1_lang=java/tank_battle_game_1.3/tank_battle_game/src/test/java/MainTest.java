import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main entry point can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply verify that the main method can be called
        // This test ensures the runtime entry point works correctly
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main entry point should not throw exception: " + e.getMessage());
        }
    }

    /**
     * Tests core game logic: tank movement and firing.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX());
        assertEquals(100, tank.getY());
        
        // Move tank up
        tank.move("up");
        assertEquals(100, tank.getX());
        assertEquals(90, tank.getY()); // 100 - 10 (MOVE_STEP)
        
        // Move tank right
        tank.move("right");
        assertEquals(110, tank.getX()); // 100 + 10 (MOVE_STEP)
        assertEquals(90, tank.getY());
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        assertNotNull(bullet);
        assertEquals(110, bullet.getX()); // Should match tank's position
        assertEquals(90, bullet.getY());
    }

    /**
     * Tests bullet movement.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (50, 50)
        Bullet bullet = new Bullet(50, 50);
        
        // Verify initial position
        assertEquals(50, bullet.getX());
        assertEquals(50, bullet.getY());
        
        // Move bullet up
        bullet.move();
        assertEquals(50, bullet.getX());
        assertEquals(30, bullet.getY()); // 50 - 20 (MOVE_STEP)
    }

    /**
     * Tests map boundaries.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();
        Rectangle boundaries = map.getBoundaries();
        
        assertEquals(0, boundaries.x);
        assertEquals(0, boundaries.y);
        assertEquals(800, boundaries.width);
        assertEquals(600, boundaries.height);
    }

    /**
     * Tests collision detection basics.
     */
    @Test
    public void testCollisionDetectionBasics() {
        CollisionDetector detector = new CollisionDetector();
        
        // Test with null collisions array
        assertNull(detector.getCollisions());
    }

    /**
     * Tests score board functionality.
     */
    @Test
    public void testScoreBoard() {
        ScoreBoard scoreboard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreboard.getScore());
        
        // Update score with null collisions (should not crash)
        scoreboard.updateScore(null);
        assertEquals(0, scoreboard.getScore());
        
        // Reset score
        scoreboard.resetScore();
        assertEquals(0, scoreboard.getScore());
    }
}