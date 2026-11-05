/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {
    
    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     * This verifies that all core components are properly linked and functional.
     */
    public void testGameInitializationAndExecution() {
        // Create a new instance of the Game class
        Game game = new Game();
        
        // Verify that the game was initialized correctly
        assert game != null : "Game should be initialized";
        
        // Verify that game entities are properly created
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemies array should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Verify that the game components have correct initial values
        assert game.getPlayer().getHealth() == 100 : "Player health should be 100";
        assert game.getEnemies().length == 10 : "Enemies array should have 10 elements";
        assert game.getBullets().length == 100 : "Bullets array should have 100 elements";
        assert game.getMap().getWidth() == 800 : "Map width should be 800";
        assert game.getMap().getHeight() == 600 : "Map height should be 600";
    }
    
    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies that the collision detection logic works correctly for a simple case.
     */
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Verify that the bullet exists in the game
        assert game.getBullets()[0] == bullet : "Bullet should be added to the game";
        
        // Perform collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        assert game.getBullets()[0] == null : "Bullet should be removed after collision";
        
        // Verify that player health was reduced
        assert player.getHealth() == 90 : "Player health should be reduced by 10";
    }
}