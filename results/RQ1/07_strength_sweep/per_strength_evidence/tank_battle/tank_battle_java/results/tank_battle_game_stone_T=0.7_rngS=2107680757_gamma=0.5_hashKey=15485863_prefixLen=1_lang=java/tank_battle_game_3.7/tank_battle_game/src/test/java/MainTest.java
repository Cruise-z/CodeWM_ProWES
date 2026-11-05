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
        
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at position (120, 100) - within collision range
        Bullet bullet = new Bullet(120, 100, 0);
        
        // Add bullet to game
        Bullet[] newBullets = new Bullet[game.getBullets().length + 1];
        System.arraycopy(game.getBullets(), 0, newBullets, 0, game.getBullets().length);
        newBullets[game.getBullets().length] = bullet;
        game.setBullets(newBullets);
        
        // Store initial health
        int initialHealth = tank.getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that collision occurred and health decreased
        assert tank.getHealth() == initialHealth - 10 : 
            "Tank health should decrease by 10 after collision";
        
        // Verify that bullet was removed from the game
        Bullet[] remainingBullets = game.getBullets();
        assert remainingBullets.length == 0 : 
            "Bullet should be removed after collision";
    }
}