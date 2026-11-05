import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main entry point can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply invoke the main method to ensure no exceptions occur
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Test basic functionality of the Tank class.
     * Verifies tank movement and firing behavior.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX());
        assertEquals(100, tank.getY());
        assertEquals(100, tank.getHealth());
        
        // Move the tank
        tank.move();
        
        // Verify position after moving
        assertEquals(105, tank.getX()); // SPEED is 5
        assertEquals(100, tank.getY());
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created at correct position
        assertNotNull(bullet);
        assertEquals(100, bullet.getX());
        assertEquals(100, bullet.getY());
    }

    /**
     * Test basic functionality of the Bullet class.
     * Verifies bullet movement.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (50, 50)
        Bullet bullet = new Bullet(50, 50);
        
        // Verify initial position
        assertEquals(50, bullet.getX());
        assertEquals(50, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify position after moving
        assertEquals(60, bullet.getX()); // SPEED is 10
        assertEquals(50, bullet.getY());
    }

    /**
     * Test basic functionality of the Map class.
     * Verifies map boundaries.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Verify map dimensions
        assertEquals(0, boundaries.x);
        assertEquals(0, boundaries.y);
        assertEquals(800, boundaries.width);
        assertEquals(600, boundaries.height);
    }

    /**
     * Test basic functionality of the CollisionDetector class.
     * Verifies collision detection logic with simple case.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Game game = new Game();
        CollisionDetector detector = new CollisionDetector();
        
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Fire a bullet from player
        Bullet playerBullet = player.fire();
        game.addBullet(playerBullet);
        
        // Verify bullet exists
        assertNotNull(bullets[0]);
        
        // Run collision detection
        detector.detectCollisions(game);
        
        // Bullet should be removed due to collision with map boundary (since tank is at (100,100) and bullet at (100,100))
        // Actually, let's modify this test to have a clearer collision
        // Reset bullets
        game = new Game();
        detector = new CollisionDetector();
        player = game.getPlayer();
        bullets = game.getBullets();
        
        // Fire bullet at a position that will collide with enemy tank
        // Manually place an enemy tank at a known position
        Tank enemy = new Tank(110, 100); // Position close to where player bullet will be
        
        // Add this enemy to game's enemies array
        game.getEnemies()[0] = enemy;
        
        // Fire bullet from player
        Bullet bullet = player.fire();
        game.addBullet(bullet);
        
        // Run collision detection
        detector.detectCollisions(game);
        
        // Bullet should be removed due to collision with enemy tank
        assertNull(bullets[0]); // Bullet should be removed
    }

    /**
     * Test basic functionality of the ScoreBoard class.
     * Verifies score updates.
     */
    @Test
    public void testScoreBoard() {
        // Create score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased
        assertEquals(10, scoreBoard.getScore());
        
        // Update score again
        scoreBoard.updateScore();
        
        // Verify score increased again
        assertEquals(20, scoreBoard.getScore());
    }

    /**
     * Test that Game class can be instantiated and run without exceptions.
     * Verifies the orchestration component works correctly.
     */
    @Test
    public void testGameOrchestration() {
        // Create game instance
        Game game = new Game();
        
        // Verify game components are initialized
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Run game for a few iterations
        assertDoesNotThrow(() -> {
            // Just run once for testing purposes
            game.run();
        });
    }
}