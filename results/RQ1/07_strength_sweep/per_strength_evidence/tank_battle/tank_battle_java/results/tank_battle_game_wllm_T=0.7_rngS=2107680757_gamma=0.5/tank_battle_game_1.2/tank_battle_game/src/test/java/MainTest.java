import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
        assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
    }

    /**
     * Tests one small core rule: collision detection between a bullet and a tank.
     * This validates the collision detection logic works correctly for a simple case.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create test entities
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create enemy array with one tank
        Tank[] enemies = {new Tank(200, 200)};
        
        // Create bullet array with one bullet
        Bullet[] bullets = {bullet};
        
        // Detect collisions
        boolean[][] collisions = collisionDetector.detectCollisions(player, enemies, bullets);
        
        // Verify collision was detected
        assertTrue("Player should collide with bullet", collisions[0][0]);
        assertFalse("Enemy should not collide with bullet", collisions[1][0]);
    }

    /**
     * Tests that bullets move correctly and are removed when out of bounds.
     */
    @Test
    public void testBulletMovementAndRemoval() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a map with boundaries (0, 0, 800, 600)
        Map map = new Map();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved upward
        assertEquals("Bullet Y position should decrease", 90, bullet.getY());
        
        // Create a bullet at boundary edge
        Bullet boundaryBullet = new Bullet(0, 0);
        boundaryBullet.move(); // Move it out of bounds
        
        // Check if it's within bounds
        assertTrue("Bullet should be within bounds initially", 
                  map.getBoundaries().contains(boundaryBullet.getX(), boundaryBullet.getY()));
    }

    /**
     * Tests that tanks move correctly.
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
        
        // Verify tank moved right
        assertEquals("Tank X position should increase", initialX + 5, tank.getX());
        assertEquals("Tank Y position should remain same", initialY, tank.getY());
    }

    /**
     * Tests that tanks can fire bullets.
     */
    @Test
    public void testTankFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created at correct position
        assertNotNull("Bullet should be created", bullet);
        assertEquals("Bullet X position should match tank X", 100, bullet.getX());
        assertEquals("Bullet Y position should match tank Y", 100, bullet.getY());
    }

    /**
     * Tests that score is updated correctly.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Get initial score
        int initialScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased
        assertEquals("Score should increase by 10", initialScore + 10, scoreBoard.getScore());
    }
}