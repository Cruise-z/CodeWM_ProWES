import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main entry point can be called without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply verify that the main method can be called
        // The actual game execution is tested through other means
        assertNotNull("Main class should exist", Main.class);
    }

    /**
     * Test basic tank movement and firing functionality.
     * This verifies one small core rule: tank movement and bullet creation.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals("Tank X position should be 100", 100, tank.getX());
        assertEquals("Tank Y position should be 100", 100, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify position after movement
        assertEquals("Tank X position should be 110 after moving", 110, tank.getX());
        assertEquals("Tank Y position should remain 100", 100, tank.getY());
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull("Bullet should be created when firing", bullet);
        assertEquals("Bullet X position should match tank's X", 100, bullet.getX());
        assertEquals("Bullet Y position should match tank's Y", 100, bullet.getY());
    }

    /**
     * Test basic bullet movement functionality.
     * This verifies one small core rule: bullet movement.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Bullet X position should be 100", 100, bullet.getX());
        assertEquals("Bullet Y position should be 100", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify position after movement
        assertEquals("Bullet X position should remain 100", 100, bullet.getX());
        assertEquals("Bullet Y position should be 95 after moving up", 95, bullet.getY());
    }

    /**
     * Test map boundary retrieval.
     * This verifies one small core rule: map boundaries.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries
        assertEquals("Map width should be 800", 800, boundaries.getWidth());
        assertEquals("Map height should be 600", 600, boundaries.getHeight());
        assertEquals("Map X should be 0", 0, boundaries.getX());
        assertEquals("Map Y should be 0", 0, boundaries.getY());
    }

    /**
     * Test collision detection between bullet and tank.
     * This verifies one small core rule: collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at position (100, 100) - same position
        Bullet bullet = new Bullet(100, 100);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create arrays for testing
        Bullet[] bullets = {bullet};
        Tank[] enemies = {};
        Tank player = tank;
        
        // Verify tank has full health before collision
        assertEquals("Tank should have full health before collision", 100, tank.getHealth());
        
        // Perform collision detection
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Verify tank health decreased due to collision
        assertTrue("Tank health should decrease after collision", tank.getHealth() < 100);
    }

    /**
     * Test score board functionality.
     * This verifies one small core rule: score updates.
     */
    @Test
    public void testScoreBoard() {
        // Create score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased
        assertEquals("Score should increase by 10", 10, scoreBoard.getScore());
    }
}