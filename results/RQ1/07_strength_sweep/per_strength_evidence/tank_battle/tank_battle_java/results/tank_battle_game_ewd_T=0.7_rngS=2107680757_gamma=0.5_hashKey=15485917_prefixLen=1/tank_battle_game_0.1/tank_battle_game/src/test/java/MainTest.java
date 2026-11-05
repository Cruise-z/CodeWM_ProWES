/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by creating a game instance and verifying
     * that all required components are properly initialized.
     */
    public void testBasicRuntimeWiring() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null;
        assert game.getPlayer() != null;
        assert game.getEnemies() != null;
        assert game.getBullets() != null;
        assert game.getMap() != null;
        assert game.getCollisionDetector() != null;
        assert game.getScoreBoard() != null;
        
        // Verify player tank properties
        assert game.getPlayer().getX() == 100;
        assert game.getPlayer().getY() == 100;
        assert game.getPlayer().getHealth() == 10;
        
        // Verify enemy tanks are created
        assert game.getEnemies().length == 5;
        for (int i = 0; i < game.getEnemies().length; i++) {
            assert game.getEnemies()[i] != null;
            assert game.getEnemies()[i].getX() == 200 + i * 50;
            assert game.getEnemies()[i].getY() == 50;
            assert game.getEnemies()[i].getHealth() == 10;
        }
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies that the collision detection logic works correctly for a simple case.
     */
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100, 10);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        boolean bulletRemoved = true;
        for (Bullet b : game.getBullets()) {
            if (b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assert bulletRemoved : "Bullet should be removed after collision";
        
        // Verify that player health decreased
        assert game.getPlayer().getHealth() == 0 : "Player health should decrease after being hit";
    }
}