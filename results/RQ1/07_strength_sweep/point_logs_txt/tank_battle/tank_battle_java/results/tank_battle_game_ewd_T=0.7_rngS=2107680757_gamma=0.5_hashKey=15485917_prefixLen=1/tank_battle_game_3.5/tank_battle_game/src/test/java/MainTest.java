/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {
    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     */
    public void testGameInstantiationAndRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be instantiated";
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemies array should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Run the game (this should not throw any exceptions)
        game.run();
    }
    
    /**
     * Tests one small core rule: collision detection between tank and bullet.
     */
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get game components
        Tank player = game.getPlayer();
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Create a bullet at the same position as the player
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add bullet to the game
        Bullet[] bullets = game.getBullets();
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
        
        // Verify initial state
        assert player.getHealth() == 100 : "Player health should start at 100";
        
        // Detect collisions
        collisionDetector.detectCollisions(game);
        
        // Verify that player health decreased due to collision
        assert player.getHealth() == 90 : "Player health should decrease by 10 after collision";
    }
}