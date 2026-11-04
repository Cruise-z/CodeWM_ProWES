/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     * This is a smoke test to verify the core infrastructure works.
     */
    public void testGameInstantiationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks array should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Verify that the game can run without throwing exceptions
        try {
            game.run();
        } catch (Exception e) {
            assert false : "Game should run without throwing exceptions: " + e.getMessage();
        }
    }

    /**
     * Tests one small core rule: collision detection between tank and bullet.
     * This verifies that the collision detection logic works correctly for a simple case.
     */
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Get the player tank and set its position
        Tank player = game.getPlayer();
        player.setX(100);
        player.setY(100);
        
        // Create a bullet at the same position as the player (should collide)
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the player's health was reduced
        assert player.getHealth() == 90 : "Player health should be reduced by 10";
        
        // Verify that the bullet was removed
        boolean bulletRemoved = true;
        for (Bullet b : game.getBullets()) {
            if (b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assert bulletRemoved : "Bullet should be removed after collision";
    }
}