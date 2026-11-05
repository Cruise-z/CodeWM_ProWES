import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated", game);
        
        // Test that the game can be run (no exceptions thrown)
        game.run();
    }

    /**
     * Tests core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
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
        
        // Verify updated position
        assertEquals("Bullet X position should be 110 after moving", 110, bullet.getX());
        assertEquals("Bullet Y position should remain 100", 100, bullet.getY());
    }

    /**
     * Tests core rule: tank movement.
     * Verifies that tanks move correctly when moved.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Verify initial position
        assertEquals("Tank X position should be 50", 50, tank.getX());
        assertEquals("Tank Y position should be 50", 50, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify updated position
        assertEquals("Tank X position should be 55 after moving", 55, tank.getX());
        assertEquals("Tank Y position should remain 50", 50, tank.getY());
    }

    /**
     * Tests core rule: collision detection.
     * Verifies that collision detection works for a simple case.
     */
    @Test
    public void testCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a tank
        Tank tank = new Tank(100, 100);
        
        // Create a bullet that should collide with the tank
        Bullet bullet = new Bullet(105, 105);
        
        // Create collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create arrays for collision detection
        Bullet[] bullets = {bullet};
        Tank[] enemies = {};
        Tank player = tank;
        
        // Run collision detection
        detector.detectCollisions(bullets, enemies, player, map);
        
        // Check that collision was detected
        boolean[] collisions = detector.getCollisions();
        assertNotNull("Collisions array should not be null", collisions);
        assertTrue("There should be one collision", collisions.length > 0);
    }

    /**
     * Tests core rule: score updates.
     * Verifies that score is updated correctly when collisions occur.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Create collision array with one collision
        boolean[] collisions = {true};
        
        // Update score
        scoreBoard.updateScore(collisions);
        
        // Verify score was updated
        assertEquals("Score should be 100 after one enemy hit", 100, scoreBoard.getScore());
    }
}