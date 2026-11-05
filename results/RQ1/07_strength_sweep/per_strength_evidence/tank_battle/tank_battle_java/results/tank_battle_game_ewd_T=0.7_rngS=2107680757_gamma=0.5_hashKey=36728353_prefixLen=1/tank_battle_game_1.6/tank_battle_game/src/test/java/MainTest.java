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
        // Create and run the game - this should not throw any exceptions
        Game game = new Game();
        game.run();
        
        // Verify that game entities were properly initialized
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
    }

    /**
     * Tests the core collision detection rule.
     * Verifies that a bullet colliding with a tank reduces the tank's health.
     */
    @Test
    public void testCollisionDetectionReducesTankHealth() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Store initial health
        int initialHealth = player.getHealth();
        
        // Create a bullet at the same position as the player
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run a simulation step which should trigger collision detection
        game.simulateGameStep();
        
        // Verify that the player's health was reduced
        assertTrue(player.getHealth() < initialHealth);
    }

    /**
     * Tests that the score board correctly increments score.
     */
    @Test
    public void testScoreBoardUpdatesScore() {
        // Create a game instance
        Game game = new Game();
        
        // Get the score board
        ScoreBoard scoreBoard = game.getScoreBoard();
        
        // Store initial score
        int initialScore = scoreBoard.getScore();
        
        // Run a simulation step which should update the score
        game.simulateGameStep();
        
        // Verify that the score was incremented
        assertTrue(scoreBoard.getScore() > initialScore);
    }
}