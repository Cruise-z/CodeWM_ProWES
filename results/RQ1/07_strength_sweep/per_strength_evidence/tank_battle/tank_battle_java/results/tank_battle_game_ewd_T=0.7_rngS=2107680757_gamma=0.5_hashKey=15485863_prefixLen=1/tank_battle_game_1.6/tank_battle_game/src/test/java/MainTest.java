/**
 * Protocol-level test for the Tank Game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {
    
    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     * This verifies that all core components can be properly linked together.
     */
    public void testBasicRuntimeWiring() {
        // Create a new game instance - this tests the basic wiring
        Game game = new Game();
        
        // Verify that all essential components were initialized
        assert game != null : "Game should be instantiated";
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Test that the game can be stopped
        game.stop();
        assert !game.isRunning() : "Game should be stopped after calling stop()";
    }
    
    /**
     * Tests one small core rule: collision detection between a bullet and a tank.
     * This verifies the collision detection logic works correctly.
     */
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a tank at a known position
        Tank tank = new Tank(100, 100);
        
        // Create a bullet that should collide with the tank
        Bullet bullet = new Bullet(110, 110); // Position close enough to collide
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Manually call collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the tank's health was reduced
        assert tank.getHealth() == 90 : "Tank health should be reduced by 10";
        
        // Verify that the bullet was removed
        Bullet[] bullets = game.getBullets();
        assert bullets.length == 0 : "Bullet should be removed after collision";
    }
}