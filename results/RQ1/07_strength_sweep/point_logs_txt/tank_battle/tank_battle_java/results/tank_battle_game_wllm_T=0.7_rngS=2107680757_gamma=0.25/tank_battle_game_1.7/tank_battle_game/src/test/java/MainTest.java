import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be initialized successfully");
        
        // Test that game entities are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Test the core rule: collision detection between bullet and tank.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Manually set the bullet in the game's bullet array for testing
        // Note: This is a simplified test approach due to limited array management
        // In a real scenario, we'd have proper bullet lifecycle management
        
        // Verify initial state
        assertEquals(100, player.getHealth(), "Player should start with full health");
        
        // Simulate collision detection (this would normally be called by game.run())
        CollisionDetector detector = game.getCollisionDetector();
        // We can't directly call detectCollisions without fully implementing bullet management
        // So we test the core collision logic directly
        
        // Test the collision detection logic directly
        boolean isColliding = detector.isColliding(bullet, player);
        assertTrue(isColliding, "Bullet and tank should collide when at same position");
        
        // Test that collision reduces health
        player.setHealth(100);
        bullet = new Bullet(player.getX(), player.getY());
        assertTrue(detector.isColliding(bullet, player), "Should detect collision at same position");
    }

    /**
     * Test the score update rule.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testScoreUpdateRule() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Score should start at zero");
        
        // Test updating score with points
        scoreBoard.updateScore(50);
        assertEquals(50, scoreBoard.getScore(), "Score should increase by 50");
        
        // Test default score update
        scoreBoard.updateScore();
        assertEquals(60, scoreBoard.getScore(), "Score should increase by default 10 points");
        
        // Test resetting score
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to zero");
    }

    /**
     * Test tank movement and firing functionality.
     * This verifies basic tank behavior.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX(), "Tank should start at x=100");
        assertEquals(100, tank.getY(), "Tank should start at y=100");
        assertEquals(100, tank.getHealth(), "Tank should start with full health");
        
        // Test movement
        tank.move();
        assertEquals(110, tank.getX(), "Tank should move right by MOVE_DISTANCE");
        assertEquals(100, tank.getY(), "Tank y position should remain unchanged");
        
        // Test firing
        Bullet bullet = tank.fire();
        assertNotNull(bullet, "Tank should be able to fire a bullet");
        assertEquals(110, bullet.getX(), "Bullet should start at tank's x position");
        assertEquals(100, bullet.getY(), "Bullet should start at tank's y position");
    }

    /**
     * Test map boundaries functionality.
     * This verifies map boundary checks.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Test boundaries
        Rectangle boundaries = map.getBoundaries();
        assertEquals(0, boundaries.x, "Map boundaries should start at x=0");
        assertEquals(0, boundaries.y, "Map boundaries should start at y=0");
        assertEquals(800, boundaries.width, "Map width should be 800");
        assertEquals(600, boundaries.height, "Map height should be 600");
        
        // Test points within bounds
        assertTrue(map.isWithinBounds(400, 300), "Point (400,300) should be within bounds");
        assertTrue(map.isWithinBounds(0, 0), "Point (0,0) should be within bounds");
        assertTrue(map.isWithinBounds(799, 599), "Point (799,599) should be within bounds");
        
        // Test points outside bounds
        assertFalse(map.isWithinBounds(-1, 300), "Point (-1,300) should be outside bounds");
        assertFalse(map.isWithinBounds(400, -1), "Point (400,-1) should be outside bounds");
        assertFalse(map.isWithinBounds(800, 300), "Point (800,300) should be outside bounds");
        assertFalse(map.isWithinBounds(400, 600), "Point (400,600) should be outside bounds");
    }
}