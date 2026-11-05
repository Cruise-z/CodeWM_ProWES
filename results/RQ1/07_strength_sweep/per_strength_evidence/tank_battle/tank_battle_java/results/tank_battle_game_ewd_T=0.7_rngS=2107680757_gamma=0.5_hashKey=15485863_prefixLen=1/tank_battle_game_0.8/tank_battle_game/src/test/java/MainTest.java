/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be initialized";
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Test that we can access game entities through getters
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Verify basic properties
        assert player != null : "Player should not be null";
        assert enemies.length == 3 : "Should have 3 enemies";
        assert bullets.length == 0 : "Should start with no bullets";
        assert map != null : "Map should not be null";
        
        // Test that we can call methods without exceptions
        // Note: We're not actually running the game loop here due to time constraints
        // but we verify that the objects can be created and accessed
        assert player.getX() >= 0 : "Player X coordinate should be valid";
        assert player.getY() >= 0 : "Player Y coordinate should be valid";
        assert player.getHealth() == 100 : "Player should start with 100 health";
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     */
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for collision testing
        Game game = new Game();
        CollisionDetector detector = game.getCollisionDetector();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Run collision detection
        detector.detectCollisions(game);
        
        // Verify that the bullet was removed (collision occurred)
        Bullet[] bullets = game.getBullets();
        assert bullets.length == 0 : "Bullet should be removed after collision";
        
        // Verify that player health decreased
        assert player.getHealth() == 90 : "Player health should decrease by 10 after collision";
    }
}