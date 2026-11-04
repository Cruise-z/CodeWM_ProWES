/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {
    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This validates the basic runtime wiring of the application.
     */
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Run the game once - this should not throw any exceptions
        game.run();
        
        // Verify that the game components were initialized correctly
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks array should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
    }
    
    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works as expected.
     */
    public void testBasicCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and move it to a known position
        Tank player = game.getPlayer();
        player.setX(100);
        player.setY(100);
        
        // Fire a bullet from the player
        Bullet playerBullet = player.fire();
        playerBullet.setX(115); // Position the bullet where it should collide with the tank
        playerBullet.setY(115);
        
        // Add the bullet to the game
        Bullet[] newBullets = new Bullet[game.getBullets().length + 1];
        System.arraycopy(game.getBullets(), 0, newBullets, 0, game.getBullets().length);
        newBullets[game.getBullets().length] = playerBullet;
        game.setBullets(newBullets);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player's health was reduced
        assert player.getHealth() == 90 : "Player health should be reduced by 10";
        
        // Verify that the bullet was removed
        assert game.getBullets().length == 0 : "Bullet should be removed after collision";
    }
}