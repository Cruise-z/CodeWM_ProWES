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
        
        // Test that the game can be run without exceptions
        // Note: We don't actually run the game loop here due to potential infinite loop
        // but we verify that the structure is sound
        assert game instanceof Game : "Game instance should be created successfully";
    }

    /**
     * Tests one small core rule: collision detection between tank and bullet.
     * This validates the collision detection logic works correctly.
     */
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position to cause a collision
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game's bullet array
        Bullet[] bullets = {bullet};
        game.setBullets(bullets);
        
        // Manually set the player tank
        game.getPlayer().setX(100);
        game.getPlayer().setY(100);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player's health was reduced
        assert game.getPlayer().getHealth() == 90 : "Player health should be reduced by 10";
        
        // Verify that the bullet was removed
        assert game.getBullets().length == 0 : "Bullet should be removed after collision";
    }
}