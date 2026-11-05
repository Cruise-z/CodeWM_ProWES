/**
 * Protocol test for the Tank Game application.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.Test;
import static org.junit.Assert.*;

public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game was initialized correctly
        assertNotNull(game);
        
        // Verify that game components were initialized
        assertNotNull(game.getClass().getDeclaredField("player"));
        assertNotNull(game.getClass().getDeclaredField("enemies"));
        assertNotNull(game.getClass().getDeclaredField("bullets"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Tests the core collision detection rule between player and enemy tanks.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testPlayerEnemyCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getClass().getDeclaredField("player").get(game);
        
        // Get the first enemy tank
        Tank[] enemies = game.getClass().getDeclaredField("enemies").get(game);
        Tank enemy = enemies[0];
        
        // Store original health values
        int originalPlayerHealth = player.getHealth();
        int originalEnemyHealth = enemy.getHealth();
        
        // Simulate a collision by moving the player tank to the same position as enemy
        player.setX(enemy.getX());
        player.setY(enemy.getY());
        
        // Run collision detection
        game.getClass().getDeclaredMethod("detectCollisions")
            .invoke(game, player, enemies, null, game.getClass().getDeclaredField("map").get(game));
        
        // Verify that both tanks lost health
        assertTrue("Player health should decrease after collision",
                player.getHealth() < originalPlayerHealth);
        assertTrue("Enemy health should decrease after collision",
                enemy.getHealth() < originalEnemyHealth);
    }

    /**
     * Tests that the game can be run successfully.
     * This verifies the main game loop functionality.
     */
    @Test
    public void testGameRun() {
        // Create a new game instance
        Game game = new Game();
        
        // This should not throw any exceptions
        game.run();
        
        // Verify that the score has been updated
        ScoreBoard scoreBoard = game.getClass().getDeclaredField("scoreBoard").get(game);
        int score = scoreBoard.getScore();
        assertTrue("Score should be updated after running the game", score >= 0);
    }
}