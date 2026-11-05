import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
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
        assertNotNull(game, "Game should be instantiated successfully");
        
        // Test that game components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests the core collision detection rule.
     * Verifies that a bullet correctly collides with a tank.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Verify the collision detection works
        collisionDetector.detectCollisions(game);
        
        // Since the bullet and tank are at the same position, 
        // the tank's health should have decreased
        assertTrue(player.getHealth() < 100, "Player health should decrease after collision");
    }

    /**
     * Tests that the score board updates correctly.
     */
    @Test
    public void testScoreUpdateRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the score board
        ScoreBoard scoreBoard = game.getScoreBoard();
        
        // Store initial score
        int initialScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score has increased
        assertEquals(initialScore + 1, scoreBoard.getScore(), "Score should increase by 1");
    }
}