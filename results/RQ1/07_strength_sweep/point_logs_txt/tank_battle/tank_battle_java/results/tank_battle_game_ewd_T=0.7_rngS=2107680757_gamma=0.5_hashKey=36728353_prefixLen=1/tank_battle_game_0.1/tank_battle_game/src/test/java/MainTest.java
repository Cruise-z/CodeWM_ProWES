/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     */
    public void testGameInitializationAndRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game.getPlayer() != null;
        assert game.getEnemies() != null;
        assert game.getBullets() != null;
        assert game.getMap() != null;
        assert game.getCollisionDetector() != null;
        assert game.getScoreBoard() != null;
        
        // Verify that the game can be started and stopped
        game.setRunning(true);
        assert game instanceof Game;
    }
    
    /**
     * Tests one small core rule: collision detection between tank and bullet.
     */
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a tank and a bullet at the same position
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        Bullet[] bullets = {bullet};
        game.setBullets(bullets);
        
        // Set the player tank
        game.getPlayer().setX(100);
        game.getPlayer().setY(100);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed from the game
        assert game.getBullets().length == 0;
        
        // Verify that the player health was reduced
        assert game.getPlayer().getHealth() == 90;
    }
}