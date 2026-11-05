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
        assertNotNull("Game should be initialized", game);
        
        // Run the game once to verify no exceptions occur
        game.run();
        
        // Verify that the player tank was created
        assertNotNull("Player tank should be initialized", game.getPlayer());
        
        // Verify that enemies were initialized
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        
        // Verify that bullets array was initialized
        assertNotNull("Bullets array should be initialized", game.getBullets());
    }

    /**
     * Tests one small core rule: collision detection between player and enemy.
     * This verifies the core collision logic works as expected.
     */
    @Test
    public void testPlayerEnemyCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Get the first enemy tank
        Tank[] enemies = game.getEnemies();
        Tank enemy = enemies[0];
        
        // Verify both tanks exist
        assertNotNull("Player tank should exist", player);
        assertNotNull("Enemy tank should exist", enemy);
        
        // Store original health values
        int originalPlayerHealth = player.getHealth();
        int originalEnemyHealth = enemy.getHealth();
        
        // Manually trigger collision detection to test the rule
        // We'll simulate a collision by moving the player tank to the same position as enemy
        player.setX(enemy.getX());
        player.setY(enemy.getY());
        
        // Perform collision detection
        game.detectCollisions();
        
        // Verify that both tanks lost health due to collision
        assertTrue("Player health should decrease after collision",
                player.getHealth() < originalPlayerHealth);
        assertTrue("Enemy health should decrease after collision",
                enemy.getHealth() < originalEnemyHealth);
    }

    /**
     * Tests that the score board updates correctly.
     */
    @Test
    public void testScoreBoardUpdate() {
        // Create a game instance
        Game game = new Game();
        
        // Get the score board
        ScoreBoard scoreBoard = game.getScoreBoard();
        
        // Store original score
        int originalScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify that score increased
        assertEquals("Score should increase by 10", 
                originalScore + 10, scoreBoard.getScore());
    }

    /**
     * Tests that the map boundaries are properly defined.
     */
    @Test
    public void testMapBoundaries() {
        // Create a game instance
        Game game = new Game();
        
        // Get the map
        Map map = game.getMap();
        
        // Get boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries are correctly set
        assertEquals("Map width should be 800", 800, boundaries.getWidth());
        assertEquals("Map height should be 600", 600, boundaries.getHeight());
        assertEquals("Map x should be 0", 0, boundaries.getX());
        assertEquals("Map y should be 0", 0, boundaries.getY());
    }

    /**
     * Tests that a tank can fire a bullet.
     */
    @Test
    public void testTankFiring() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet
        Bullet bullet = player.fire();
        
        // Verify that a bullet was created
        assertNotNull("Bullet should be created when firing", bullet);
        
        // Verify bullet starts at tank position
        assertEquals("Bullet X should match tank center X", 
                player.getX() + 20, bullet.getX());
        assertEquals("Bullet Y should match tank center Y", 
                player.getY() + 20, bullet.getY());
    }
}