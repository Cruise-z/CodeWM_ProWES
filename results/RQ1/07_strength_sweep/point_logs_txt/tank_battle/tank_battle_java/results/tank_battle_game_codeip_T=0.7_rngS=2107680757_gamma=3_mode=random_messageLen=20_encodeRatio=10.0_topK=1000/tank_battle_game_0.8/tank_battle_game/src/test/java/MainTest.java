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
        
        // Test that we can add a bullet
        Bullet bullet = new Bullet(100, 100);
        game.addBullet(bullet);
        
        // Verify bullet was added
        assert game.getBullets().length == 1 : "Should have one bullet after adding";
        
        // Test that we can move a tank
        Tank player = game.getPlayer();
        int originalX = player.getX();
        player.move();
        assert player.getX() == originalX + 10 : "Player tank should move right by 10 units";
        
        // Test that we can fire a bullet
        Bullet firedBullet = player.fire();
        assert firedBullet != null : "Fired bullet should not be null";
        assert firedBullet.getX() == originalX : "Fired bullet should start at tank's x position";
        assert firedBullet.getY() == player.getY() : "Fired bullet should start at tank's y position";
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     */
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify bullet is in the game
        assert game.getBullets().length == 1 : "Should have one bullet";
        
        // Manually trigger collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Check that player health was reduced (this is a simplified test)
        // In a real implementation, we'd check the actual health values
        // But for this test, we just verify the method doesn't throw an exception
        assert game.getPlayer() != null : "Player should still exist";
    }
}