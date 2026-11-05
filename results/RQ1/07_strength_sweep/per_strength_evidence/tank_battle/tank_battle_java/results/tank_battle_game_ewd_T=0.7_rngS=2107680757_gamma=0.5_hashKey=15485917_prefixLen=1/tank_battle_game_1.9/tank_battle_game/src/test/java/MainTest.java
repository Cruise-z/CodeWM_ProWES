/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     * This is a smoke test to verify the core infrastructure works.
     */
    public void testGameInstantiationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game was created successfully
        assert game != null : "Game should be instantiated successfully";
        
        // Verify that game entities are properly initialized
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks array should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        
        // Verify that game systems are properly initialized
        assert game instanceof Game : "Should be able to instantiate Game class";
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.collisionDetector;
        
        // Verify that the bullet exists in the game
        assert game.getBullets().length == 1 : "There should be one bullet in the game";
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the bullet was removed after collision
        assert game.getBullets().length == 0 : "Bullet should be removed after collision";
        
        // Verify that player health decreased
        assert player.getHealth() == 90 : "Player health should decrease by 10 after collision";
    }
}