/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Run the game once - this should not throw any exceptions
        game.run();
        
        // Verify that game components were initialized
        assert game.getPlayer() != null;
        assert game.getEnemies() != null;
        assert game.getBullets() != null;
        assert game.getMap() != null;
        assert game.getCollisionDetector() != null;
        assert game.getScoreBoard() != null;
    }

    /**
     * Tests the core collision detection rule.
     * Verifies that a bullet collides with a tank when they are close enough.
     */
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY(), 0);
        
        // Add the bullet to the game
        Bullet[] bullets = game.getBullets();
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        newBullets[bullets.length] = bullet;
        game.setBullets(newBullets);
        
        // Store initial health
        int initialPlayerHealth = player.getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that player health decreased due to collision
        assert player.getHealth() == initialPlayerHealth - 10 : 
            "Player health should decrease by 10 after collision";
        
        // Verify that the bullet was removed from the game
        Bullet[] updatedBullets = game.getBullets();
        assert updatedBullets.length == 0 : 
            "Bullet should be removed after collision";
    }
}