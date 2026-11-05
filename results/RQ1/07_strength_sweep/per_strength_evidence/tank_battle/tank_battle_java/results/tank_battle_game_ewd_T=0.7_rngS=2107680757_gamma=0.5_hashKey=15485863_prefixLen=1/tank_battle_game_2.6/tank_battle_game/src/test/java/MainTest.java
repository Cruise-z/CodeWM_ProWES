/**
 * Protocol test for the Tank Game application.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {
    
    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     */
    public void testGameInitializationAndRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game was initialized correctly
        assert game != null : "Game should be initialized";
        
        // Run the game once
        game.run();
        
        // Verify that the game execution completed without errors
        // Since run() is a single-frame simulation, we just ensure it doesn't throw exceptions
    }
    
    /**
     * Tests one small core rule: collision detection between player and enemy tanks.
     */
    public void testPlayerEnemyCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Get the first enemy tank
        Tank[] enemies = game.getEnemies();
        Tank enemy = enemies[0];
        
        // Move the player and enemy tanks to the same position to force a collision
        player.setX(100);
        player.setY(100);
        enemy.setX(100);
        enemy.setY(100);
        
        // Manually trigger collision detection
        game.detectCollisions();
        
        // Verify that both tanks have reduced health
        assert player.getHealth() < 100 : "Player health should decrease after collision";
        assert enemy.getHealth() < 100 : "Enemy health should decrease after collision";
    }
}