import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Test that game entities are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Test basic tank movement functionality.
     * This verifies one small core rule: tank movement.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX(), "Initial X position should be correct");
        assertEquals(100, tank.getY(), "Initial Y position should be correct");
        
        // Move the tank
        tank.move();
        
        // Verify updated position
        assertEquals(110, tank.getX(), "X position should increase after move");
        assertEquals(100, tank.getY(), "Y position should remain unchanged after move");
    }

    /**
     * Test basic bullet creation and movement.
     * This verifies one small core rule: bullet movement.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (200, 300)
        Bullet bullet = new Bullet(200, 300);
        
        // Verify initial position
        assertEquals(200, bullet.getX(), "Initial X position should be correct");
        assertEquals(300, bullet.getY(), "Initial Y position should be correct");
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position
        assertEquals(200, bullet.getX(), "X position should remain unchanged after move");
        assertEquals(295, bullet.getY(), "Y position should decrease after move");
    }

    /**
     * Test basic collision detection between bullet and tank.
     * This verifies one small core rule: collision detection.
     */
    @Test
    public void testBulletTankCollision() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (100, 100) - same position for simple test
        Tank tank = new Tank(100, 100);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test collision (should be true due to simple implementation)
        boolean collision = collisionDetector.isColliding(bullet, tank);
        
        // Note: Due to simplified collision logic in the implementation,
        // this may return true even with the same coordinates
        assertTrue(collision, "Bullet and tank should collide at same position");
    }

    /**
     * Test score board functionality.
     * This verifies one small core rule: score updates.
     */
    @Test
    public void testScoreBoard() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        // Add some points
        scoreBoard.addScore(100);
        
        // Verify updated score
        assertEquals(100, scoreBoard.getScore(), "Score should be updated correctly");
        
        // Reset score
        scoreBoard.resetScore();
        
        // Verify score is reset
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to zero");
    }
}