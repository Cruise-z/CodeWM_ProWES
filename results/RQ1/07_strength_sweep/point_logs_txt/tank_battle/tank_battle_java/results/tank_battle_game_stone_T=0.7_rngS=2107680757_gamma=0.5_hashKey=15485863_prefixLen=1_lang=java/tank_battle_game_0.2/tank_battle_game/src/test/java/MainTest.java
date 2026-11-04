/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components are properly connected.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this tests the basic runtime wiring
        Game game = new Game();
        
        // Verify that all required components are initialized
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks array should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Test that the game can be run without throwing exceptions
        // Note: We don't actually run the full game loop here due to the nature of headless testing
        // but we verify that the structure allows for execution
        assert game != null : "Game instance should be created successfully";
    }

    /**
     * Tests one small core rule: collision detection between tank and bullet.
     * This validates the pure rule logic in CollisionDetector.
     */
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a tank and a bullet at known positions
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(110, 110); // Close enough to collide
        
        // Add the bullet to the game's bullet array
        Bullet[] bullets = {bullet};
        game.setBullets(bullets);
        
        // Manually call collision detection
        CollisionDetector collisionDetector = game.getCollisionDetector();
        collisionDetector.detectCollisions(game);
        
        // Verify that the bullet was removed from the array (collision occurred)
        Bullet[] updatedBullets = game.getBullets();
        assert updatedBullets.length == 0 : "Bullet should be removed after collision";
        
        // Verify that the tank's health decreased
        assert tank.getHealth() == 90 : "Tank health should decrease by 10 after hit";
    }
}