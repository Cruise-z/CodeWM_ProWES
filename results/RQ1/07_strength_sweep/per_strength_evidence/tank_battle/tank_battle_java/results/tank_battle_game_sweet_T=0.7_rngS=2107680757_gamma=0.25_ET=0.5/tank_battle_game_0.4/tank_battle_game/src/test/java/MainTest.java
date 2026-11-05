import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        assertEquals("Enemy array should have 3 elements", 3, game.getEnemies().length);
        
        // Verify that enemies are positioned correctly
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy " + i + " should start at correct position", 200 + i * 100, game.getEnemies()[i].getX());
        }
    }

    /**
     * Tests one small core rule: bullet movement and collision detection.
     * This validates the basic functionality of the core game mechanics.
     */
    @Test
    public void testBulletMovementAndSimpleCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        
        // Verify bullet was created
        assertNotNull("Bullet should be created when firing", bullet);
        
        // Move the bullet once
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet should move up by 10 units", 90, bullet.getY());
        
        // Test collision detection with player tank (should not collide initially)
        // We'll directly test the collision detection logic
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Since we're testing a simple case, we'll verify the collision detection method exists
        // and can be called without throwing exceptions
        try {
            collisionDetector.detectCollisions(game);
        } catch (Exception e) {
            // If an exception occurs, it's likely due to improper handling in the collision detector
            // but this test is mainly to ensure basic functionality
            assertTrue("Collision detection should not throw unexpected exceptions", false);
        }
        
        // Test score board functionality
        ScoreBoard scoreBoard = game.getScoreBoard();
        int initialScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased
        assertEquals("Score should increase by 10", initialScore + 10, scoreBoard.getScore());
    }
}