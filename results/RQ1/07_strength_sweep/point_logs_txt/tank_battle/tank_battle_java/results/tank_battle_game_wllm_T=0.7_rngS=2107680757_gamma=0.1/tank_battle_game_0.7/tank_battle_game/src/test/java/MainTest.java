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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that player tank is initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        
        // Verify that enemies array is initialized
        assertNotNull(game.getEnemies(), "Enemies array should be initialized");
        
        // Verify that bullets array is initialized
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        
        // Verify that map is initialized
        assertNotNull(game.getMap(), "Map should be initialized");
        
        // Verify that collision detector is initialized
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        
        // Verify that score board is initialized
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a simple scenario for testing collision
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(105, 105); // Close enough to collide
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create a score board for testing
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Create an array of enemies with one enemy tank
        Tank[] enemies = new Tank[1];
        enemies[0] = new Tank(200, 200);
        
        // Create a bullets array with our bullet
        Bullet[] bullets = new Bullet[1];
        bullets[0] = bullet;
        
        // Before collision, player health should be full
        assertEquals(100, player.getHealth(), "Player health should start at 100");
        
        // Before collision, score should be 0
        assertEquals(0, scoreBoard.getScore(), "Score should start at 0");
        
        // Detect collisions
        detector.detectCollisions(bullets, enemies, player, scoreBoard);
        
        // After collision, player health should be reduced
        assertEquals(90, player.getHealth(), "Player health should be reduced by 10 after collision");
        
        // After collision, score should be increased
        assertEquals(10, scoreBoard.getScore(), "Score should be increased by 10 after hitting player");
    }

    /**
     * Tests that the game can be stopped properly.
     */
    @Test
    public void testGameStop() {
        Game game = new Game();
        
        // Initially game should be running
        assertTrue(game.isRunning(), "Game should be running initially");
        
        // Stop the game
        game.stop();
        
        // Game should not be running after stopping
        assertFalse(game.isRunning(), "Game should not be running after stopping");
    }
}