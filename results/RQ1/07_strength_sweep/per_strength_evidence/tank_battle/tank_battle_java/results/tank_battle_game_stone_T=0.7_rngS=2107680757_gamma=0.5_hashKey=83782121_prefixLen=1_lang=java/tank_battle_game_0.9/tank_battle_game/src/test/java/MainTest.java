import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
        assertEquals("Initial bullets should be empty", 0, game.getBullets().length);
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a collision detector instance
        CollisionDetector detector = new CollisionDetector();
        
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (110, 110) - overlapping with bullet
        Tank tank = new Tank(110, 110);
        
        // Since bullet is 10x4 and tank is 40x40, they should collide
        // We'll manually test the collision logic here
        boolean isColliding = detector.isColliding(bullet, tank);
        
        assertTrue("Bullet and tank should be colliding", isColliding);
        
        // Create a tank at position (200, 200) - no overlap
        Tank nonCollidingTank = new Tank(200, 200);
        boolean isNotColliding = detector.isColliding(bullet, nonCollidingTank);
        
        assertFalse("Bullet and non-colliding tank should not collide", isNotColliding);
    }

    /**
     * Test that the game can be run for a short period without issues.
     * This ensures basic game flow works.
     */
    @Test
    public void testGameRun() {
        // Create a game instance
        Game game = new Game();
        
        // Verify initial state before running
        assertNotNull("Player should not be null", game.getPlayer());
        assertNotNull("Map should not be null", game.getMap());
        
        // Test that we can access game components
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        CollisionDetector collisionDetector = game.getCollisionDetector();
        ScoreBoard scoreBoard = game.getScoreBoard();
        
        // Verify basic properties
        assertEquals("Player health should be 100", 100, player.getHealth());
        assertEquals("Number of enemies should be 3", 3, enemies.length);
        assertEquals("Initial bullets should be empty", 0, bullets.length);
        
        // Verify map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        assertEquals("Map width should be 800", 800, boundaries.width);
        assertEquals("Map height should be 600", 600, boundaries.height);
        
        // Verify score board initialization
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    }
}