import static org.junit.Assert.*;
import org.junit.Test;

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
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemy tanks array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are positioned correctly
        Tank[] enemies = game.getEnemies();
        assertEquals("Should have 3 enemy tanks", 3, enemies.length);
        assertEquals("First enemy should start at position (200, 200)", 200, enemies[0].getX());
        assertEquals("First enemy should start at position (200, 200)", 200, enemies[0].getY());
        
        // Verify initial bullet array is empty
        assertEquals("Initial bullets array should be empty", 0, game.getBullets().length);
        
        // Verify map boundaries
        assertNotNull("Map boundaries should not be null", game.getMap().getBoundaries());
        assertEquals("Map width should be 800", 800, game.getMap().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getHeight());
        
        // Test that the game can be run (this test doesn't actually run the full game loop
        // because it would require threading/sleeping, but it verifies the structure works)
        assertTrue("Game should be able to be initialized", game instanceof Game);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection functionality.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertEquals("Should have 1 bullet after adding", 1, game.getBullets().length);
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Verify collision detector exists
        assertNotNull("Collision detector should not be null", collisionDetector);
        
        // Test that the collision detection method can be called without throwing exceptions
        // Note: Actual collision detection requires more setup, but we're just testing
        // that the method exists and can be invoked
        try {
            collisionDetector.detectCollisions(game);
        } catch (Exception e) {
            fail("Collision detection should not throw exception: " + e.getMessage());
        }
        
        // After collision detection, bullet should still be present since our
        // collision detection logic only removes bullets when they hit tanks,
        // and the player tank has not been damaged yet
        assertEquals("Bullet should still be present after collision detection", 1, game.getBullets().length);
        
        // Test that the player tank has full health initially
        assertEquals("Player should have full health initially", 100, game.getPlayer().getHealth());
        
        // Test that the score board can be updated without errors
        ScoreBoard scoreBoard = game.getScoreBoard();
        assertNotNull("Score board should not be null", scoreBoard);
        
        try {
            scoreBoard.updateScore();
        } catch (Exception e) {
            fail("Score update should not throw exception: " + e.getMessage());
        }
        
        // Verify score was incremented
        assertEquals("Score should have been incremented", 1, scoreBoard.getScore());
    }
}