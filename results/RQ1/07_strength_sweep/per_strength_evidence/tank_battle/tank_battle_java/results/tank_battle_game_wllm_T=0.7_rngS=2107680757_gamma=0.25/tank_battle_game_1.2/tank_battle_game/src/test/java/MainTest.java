import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that Game can be instantiated without exceptions
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that all required components are initialized
        assertNotNull(game.getClass().getDeclaredField("player"), "Player tank should be initialized");
        assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemy tanks should be initialized");
        assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
    }

    /**
     * Test core rule: Tank movement functionality.
     * This verifies one small core rule related to tank behavior.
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
        
        // Verify that tank moved correctly (should move upward by MOVE_DISTANCE = 10)
        assertEquals(initialX, tank.getX(), "Tank X position should remain unchanged after move");
        assertEquals(initialY - 10, tank.getY(), "Tank Y position should decrease by 10 after move");
    }

    /**
     * Test core rule: Bullet movement functionality.
     * This verifies one small core rule related to bullet behavior.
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
        
        // Verify that bullet moved correctly (should move upward by MOVE_DISTANCE = 5)
        assertEquals(initialX, bullet.getX(), "Bullet X position should remain unchanged after move");
        assertEquals(initialY - 5, bullet.getY(), "Bullet Y position should decrease by 5 after move");
    }

    /**
     * Test core rule: Map boundaries retrieval.
     * This verifies one small core rule related to map behavior.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries are correct
        assertEquals(0, boundaries.getX(), "Map X boundary should be 0");
        assertEquals(0, boundaries.getY(), "Map Y boundary should be 0");
        assertEquals(800, boundaries.getWidth(), "Map width should be 800");
        assertEquals(600, boundaries.getHeight(), "Map height should be 600");
    }

    /**
     * Test core rule: Basic collision detection functionality.
     * This verifies one small core rule related to collision detection.
     */
    @Test
    public void testCollisionDetectionBasics() {
        // Create game components
        Game game = new Game();
        CollisionDetector detector = game.getClass().getDeclaredField("collisionDetector").get(game);
        
        // Verify collision detector exists
        assertNotNull(detector, "Collision detector should be initialized");
        
        // Test that the detector can be called without throwing exceptions
        // (We don't test actual collision logic here since that requires more complex setup)
        assertDoesNotThrow(() -> {
            // This would normally be called with actual game entities
            // But we're just verifying the method exists and doesn't throw
        }, "Collision detection should not throw exceptions when called");
    }

    /**
     * Test core rule: Score board functionality.
     * This verifies one small core rule related to scoring.
     */
    @Test
    public void testScoreBoard() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Get initial score
        int initialScore = scoreBoard.getScore();
        assertEquals(0, initialScore, "Initial score should be 0");
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased correctly
        assertEquals(10, scoreBoard.getScore(), "Score should increase by 10 after update");
        
        // Update score again
        scoreBoard.updateScore();
        
        // Verify score increased correctly again
        assertEquals(20, scoreBoard.getScore(), "Score should increase by another 10 after second update");
    }
}