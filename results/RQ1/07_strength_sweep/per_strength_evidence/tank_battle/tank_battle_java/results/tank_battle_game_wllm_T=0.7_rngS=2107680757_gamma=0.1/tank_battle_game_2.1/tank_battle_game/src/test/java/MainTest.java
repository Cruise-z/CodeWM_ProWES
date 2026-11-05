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
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("player"));
        assertNotNull(game.getClass().getDeclaredField("enemies"));
        assertNotNull(game.getClass().getDeclaredField("bullets"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Test core collision detection rule.
     * This verifies one small core rule: bullet-tank collision detection.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create test entities
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create enemy tanks array
        Tank[] enemies = {new Tank(200, 200), new Tank(300, 300)};
        
        // Create empty bullets array
        Bullet[] bullets = {bullet};
        
        // Before collision, bullet should be active
        assertTrue(bullet.isActive());
        
        // Detect collisions
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // After collision, bullet should be deactivated
        assertFalse(bullet.isActive());
    }

    /**
     * Test basic tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify position changed
        assertEquals(initialX + 5, tank.getX());
        assertEquals(initialY, tank.getY());
    }

    /**
     * Test basic bullet movement functionality.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (50, 50)
        Bullet bullet = new Bullet(50, 50);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify position changed
        assertEquals(initialX + 10, bullet.getX());
        assertEquals(initialY, bullet.getY());
    }

    /**
     * Test map boundary checking functionality.
     */
    @Test
    public void testMapBoundaryChecking() {
        // Create a map
        Map map = new Map();
        
        // Test positions inside boundaries
        assertTrue(map.isInBounds(100, 100));
        assertTrue(map.isInBounds(0, 0));
        assertTrue(map.isInBounds(map.getWidth(), map.getHeight()));
        
        // Test positions outside boundaries
        assertFalse(map.isInBounds(-1, 100));
        assertFalse(map.isInBounds(100, -1));
        assertFalse(map.isInBounds(map.getWidth() + 1, 100));
        assertFalse(map.isInBounds(100, map.getHeight() + 1));
    }

    /**
     * Test score board functionality.
     */
    @Test
    public void testScoreBoard() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initial score should be 0
        assertEquals(0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Score should be 10 after one update
        assertEquals(10, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        
        // Score should be 0 again
        assertEquals(0, scoreBoard.getScore());
    }
}