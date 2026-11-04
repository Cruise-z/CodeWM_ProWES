import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInstantiationAndBasicRun() {
        // Verify that we can instantiate the game without exceptions
        Game game = new Game();
        assertNotNull("Game should be instantiated successfully", game);
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Test one small core rule: tank movement.
     * This validates the basic movement functionality of a tank.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that tank has moved
        assertEquals("Tank X position should have increased by 5", initialX + 5, tank.getX());
        assertEquals("Tank Y position should remain the same", initialY, tank.getY());
    }

    /**
     * Test one small core rule: bullet movement.
     * This validates the basic movement functionality of a bullet.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that bullet has moved
        assertEquals("Bullet X position should have increased by 10", initialX + 10, bullet.getX());
        assertEquals("Bullet Y position should remain the same", initialY, bullet.getY());
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This validates the basic collision detection logic.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Since we're testing the core rule, we directly test the collision method
        // Note: This is a simplified test based on the existing implementation
        boolean result = collisionDetector.isColliding(bullet, tank);
        
        // With the current implementation, this should return true due to 
        // the arbitrary collision radius being larger than the distance
        assertTrue("Bullet and tank should be detected as colliding", result);
    }

    /**
     * Test one small core rule: map boundaries.
     * This validates the map boundary retrieval functionality.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries are correctly set
        assertEquals("Map width should be 800", 800, boundaries.getWidth());
        assertEquals("Map height should be 600", 600, boundaries.getHeight());
        assertEquals("Map x should be 0", 0, boundaries.getX());
        assertEquals("Map y should be 0", 0, boundaries.getY());
    }

    /**
     * Test one small core rule: score updates.
     * This validates the basic score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Get initial score
        int initialScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.addPoints(100);
        
        // Verify score was updated
        assertEquals("Score should be incremented by 100", initialScore + 100, scoreBoard.getScore());
    }
}