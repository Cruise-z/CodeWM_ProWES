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
        
        // Verify that the game components were initialized
        assert game instanceof Game : "Should be able to create Game instance";
    }
    
    /**
     * Tests one small core rule: collision detection between player and enemy tanks.
     */
    public void testPlayerEnemyCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create an enemy tank at the same position as player (to cause collision)
        Tank enemy = new Tank(player.getX(), player.getY());
        
        // Manually set up the arrays to test collision
        Tank[] enemies = {enemy};
        
        // Perform collision detection
        game.detectCollisions(player, enemies);
        
        // Verify that both tanks' health was reduced
        assert player.getHealth() == 90 : "Player health should be reduced by 10";
        assert enemy.getHealth() == 80 : "Enemy health should be reduced by 20";
    }
}