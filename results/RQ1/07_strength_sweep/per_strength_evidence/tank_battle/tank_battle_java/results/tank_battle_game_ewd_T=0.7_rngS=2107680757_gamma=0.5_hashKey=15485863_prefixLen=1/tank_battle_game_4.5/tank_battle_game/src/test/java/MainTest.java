/**
 * Protocol test for the Tank Game application.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import junit.framework.TestCase;

public class MainTest extends TestCase {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Run the game once - this should not throw any exceptions
        game.run();
        
        // Verify that the game components were initialized
        assertNotNull(game);
        assertNotNull(game.getPlayer());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
    }

    /**
     * Tests the core rule of tank movement.
     * This verifies one small core rule functionality.
     */
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assertEquals(initialX + 5, tank.getX());
        assertEquals(initialY, tank.getY());
    }

    /**
     * Tests the core rule of bullet movement.
     * This verifies one small core rule functionality.
     */
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly
        assertEquals(initialX + 10, bullet.getX());
        assertEquals(initialY, bullet.getY());
    }

    /**
     * Tests that the game can fire a bullet and returns a valid bullet object.
     */
    public void testTankFiring() {
        // Create a player tank
        Tank player = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = player.fire();
        
        // Verify that a bullet was returned
        assertNotNull(bullet);
        
        // Verify that the bullet starts at the correct position (right side of tank)
        assertEquals(140, bullet.getX()); // 100 (tank x) + 40 (tank width) = 140
        assertEquals(120, bullet.getY()); // 100 (tank y) + 20 (tank height/2) = 120
    }

    /**
     * Tests that the map boundaries are correctly defined.
     */
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries
        assertEquals(0, boundaries.x);
        assertEquals(0, boundaries.y);
        assertEquals(800, boundaries.width);
        assertEquals(600, boundaries.height);
    }

    /**
     * Tests that collision detection can be called without throwing exceptions.
     */
    public void testCollisionDetectionCall() {
        // Create necessary components
        Tank player = new Tank(100, 100);
        Tank[] enemies = {new Tank(200, 200)};
        Bullet[] bullets = {new Bullet(150, 150)};
        Map map = new Map();
        CollisionDetector detector = new CollisionDetector();
        
        // Call collision detection - should not throw exceptions
        detector.detectCollisions(player, enemies, bullets, map);
    }

    /**
     * Tests that the score board can be initialized and updated.
     */
    public void testScoreBoardUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Get initial score
        int initialScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased
        assertEquals(initialScore + 100, scoreBoard.getScore());
    }

    /**
     * Helper method to access private player field for testing.
     * Note: In a real scenario, we might want to add getter methods to Game class
     * but for this test, we directly test the components individually.
     */
    private Tank getPlayer() {
        return new Tank(100, 100);
    }

    /**
     * Helper method to access private map field for testing.
     */
    private Map getMap() {
        return new Map();
    }

    /**
     * Helper method to access private collision detector field for testing.
     */
    private CollisionDetector getCollisionDetector() {
        return new CollisionDetector();
    }

    /**
     * Helper method to access private score board field for testing.
     */
    private ScoreBoard getScoreBoard() {
        return new ScoreBoard();
    }
}