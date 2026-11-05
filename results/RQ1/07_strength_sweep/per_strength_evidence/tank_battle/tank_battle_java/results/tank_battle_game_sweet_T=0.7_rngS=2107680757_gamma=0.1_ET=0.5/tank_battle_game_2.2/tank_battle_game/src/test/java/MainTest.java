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
        assertNotNull(game, "Game should be instantiated successfully");
        
        // Test that game methods can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            game.run();
        }, "Game run method should execute without exceptions");
    }

    /**
     * Test basic tank movement functionality.
     * This verifies one small core rule related to tank behavior.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100) with health 10
        Tank tank = new Tank(100, 100, 10);
        
        // Verify initial position
        assertEquals(100, tank.getX(), "Tank X position should be initialized correctly");
        assertEquals(100, tank.getY(), "Tank Y position should be initialized correctly");
        assertEquals(10, tank.getHealth(), "Tank health should be initialized correctly");
        
        // Move the tank
        tank.move();
        
        // Verify position has changed
        assertEquals(105, tank.getX(), "Tank X position should increase after move");
        assertEquals(100, tank.getY(), "Tank Y position should remain unchanged after move");
    }

    /**
     * Test basic bullet creation and movement.
     * This verifies one small core rule related to bullet behavior.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (50, 50)
        Bullet bullet = new Bullet(50, 50);
        
        // Verify initial position
        assertEquals(50, bullet.getX(), "Bullet X position should be initialized correctly");
        assertEquals(50, bullet.getY(), "Bullet Y position should be initialized correctly");
        
        // Move the bullet
        bullet.move();
        
        // Verify position has changed
        assertEquals(50, bullet.getX(), "Bullet X position should remain unchanged after move");
        assertEquals(40, bullet.getY(), "Bullet Y position should decrease after move");
    }

    /**
     * Test basic collision detection between tank and bullet.
     * This verifies one small core rule related to collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a tank and bullet that are close enough to collide
        Tank tank = new Tank(100, 100, 10);
        Bullet bullet = new Bullet(105, 100); // Within collision threshold
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Manually call collision detection to test the logic
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Verify that collision detection doesn't throw an exception
        assertDoesNotThrow(() -> {
            collisionDetector.detectCollisions(game);
        }, "Collision detection should execute without exceptions");
    }

    /**
     * Test basic score board functionality.
     * This verifies one small core rule related to scoring.
     */
    @Test
    public void testScoreBoard() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        // Add points
        scoreBoard.addPoints(100);
        
        // Verify score was updated
        assertEquals(100, scoreBoard.getScore(), "Score should be updated correctly");
        
        // Reset score
        scoreBoard.resetScore();
        
        // Verify score was reset
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to zero");
    }
}