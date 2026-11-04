import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that game entities are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests core collision detection rule.
     * Verifies that collision detection works correctly for a simple case.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create test entities
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Create collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Verify that the bullet and player collide (same position)
        assertTrue(detector.isColliding(bullet, player), 
                   "Bullet and player should collide when at same position");
        
        // Move player away
        player.move(); // Moves up by 10 units
        
        // Verify they no longer collide
        assertFalse(detector.isColliding(bullet, player), 
                    "Bullet and player should not collide when separated");
    }

    /**
     * Tests that the game can be run for a short period without errors.
     * This focuses on core rule execution.
     */
    @Test
    public void testGameUpdateCycle() {
        // Create a minimal game for testing
        Game game = new Game();
        
        // Test that update method doesn't throw exceptions
        assertDoesNotThrow(() -> {
            game.update();
        }, "Update method should not throw exceptions");
        
        // Test that render method doesn't throw exceptions
        assertDoesNotThrow(() -> {
            game.render();
        }, "Render method should not throw exceptions");
        
        // Test that collision detection doesn't throw exceptions
        assertDoesNotThrow(() -> {
            game.detectCollisions();
        }, "Detect collisions method should not throw exceptions");
    }

    /**
     * Tests that the game properly handles bullet removal.
     */
    @Test
    public void testBulletRemoval() {
        Game game = new Game();
        
        // Add a bullet
        Bullet bullet = game.getPlayer().fire();
        game.addBullet(bullet);
        
        // Verify bullet exists
        assertNotNull(game.getBullets()[0], "Bullet should be added to array");
        
        // Remove bullet
        game.removeBullet(0);
        
        // Verify bullet is removed
        assertNull(game.getBullets()[0], "Bullet should be removed from array");
    }

    /**
     * Tests that the score board correctly updates scores.
     */
    @Test
    public void testScoreBoardFunctionality() {
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        // Add points
        scoreBoard.addScore(100);
        
        // Verify score updated
        assertEquals(100, scoreBoard.getScore(), "Score should be updated correctly");
        
        // Add more points
        scoreBoard.addScore(50);
        
        // Verify score updated again
        assertEquals(150, scoreBoard.getScore(), "Score should accumulate correctly");
    }

    /**
     * Tests that tanks can be moved and fire bullets.
     */
    @Test
    public void testTankMovementAndFiring() {
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX(), "Initial X position should be correct");
        assertEquals(100, tank.getY(), "Initial Y position should be correct");
        
        // Move tank
        tank.move();
        
        // Verify position changed
        assertEquals(100, tank.getX(), "X position should remain unchanged after move");
        assertEquals(90, tank.getY(), "Y position should decrease after moving up");
        
        // Fire bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet created at correct position
        assertNotNull(bullet, "Bullet should be fired");
        assertEquals(100, bullet.getX(), "Bullet X position should match tank");
        assertEquals(100, bullet.getY(), "Bullet Y position should match tank");
    }

    /**
     * Tests that the game properly detects when all enemies are dead.
     */
    @Test
    public void testAllEnemiesDeadDetection() {
        Game game = new Game();
        
        // Initially, enemies should exist
        assertFalse(game.areAllEnemiesDead(), "Enemies should not be dead initially");
        
        // Kill all enemies
        for (int i = 0; i < game.getEnemies().length; i++) {
            if (game.getEnemies()[i] != null) {
                game.getEnemies()[i].takeDamage(100);
            }
        }
        
        // Verify all enemies are dead
        assertTrue(game.areAllEnemiesDead(), "All enemies should be dead after taking damage");
    }

    /**
     * Tests that the game properly handles boundary collisions.
     */
    @Test
    public void testBoundaryCollisionHandling() {
        // Create a tank near the edge of the map
        Tank tank = new Tank(-5, 100); // X position is outside left boundary
        
        // Create a map
        Map map = new Map();
        
        // Create collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Check boundary collision handling
        assertDoesNotThrow(() -> {
            detector.checkBoundaryCollision(tank, map.getBoundaries());
        }, "Boundary collision handling should not throw exceptions");
        
        // Verify tank was corrected to stay within bounds
        assertTrue(tank.getX() >= 0, "Tank X position should be corrected to stay within map");
    }
}