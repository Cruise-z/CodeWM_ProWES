/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the main entry point can be executed without errors
     * and that all core game components are properly instantiated.
     */
    public void testBasicRuntimeWiring() {
        // Test that the main class can be instantiated and run without exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            throw new RuntimeException("Main class failed to run", e);
        }
        
        // Test that Game class can be instantiated
        Game game = new Game();
        
        // Verify that all required components are initialized
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks array should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * Verifies that when a bullet hits a tank, the tank's health decreases.
     */
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and bullets
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        
        // Store initial health
        int initialHealth = player.getHealth();
        
        // Fire a bullet from player
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            game.addBullet(playerBullet);
        }
        
        // Simulate moving the bullet to the player's position
        // This simulates a collision scenario
        if (bullets[0] != null) {
            bullets[0].move(); // Move bullet
            // Manually set bullet position to match player position for collision
            bullets[0] = new Bullet(player.getX(), player.getY());
        }
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that player health decreased
        assert player.getHealth() == initialHealth - 10 : 
            "Player health should decrease by 10 after collision";
    }
}