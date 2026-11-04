/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies the basic runtime wiring.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks array should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Verify that enemy tanks are properly initialized
        Tank[] enemies = game.getEnemies();
        for (int i = 0; i < enemies.length; i++) {
            assert enemies[i] != null : "Enemy tank at index " + i + " should be initialized";
        }
        
        // Verify that the game has the correct number of enemies
        assert enemies.length == 5 : "Should have 5 enemy tanks";
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This test verifies the collision detection functionality works correctly.
     */
    public void testBulletTankCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        Bullet[] bullets = game.getBullets();
        boolean bulletRemoved = true;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assert bulletRemoved : "Bullet should be removed after hitting player tank";
        
        // Verify that player tank took damage
        assert player.getHealth() == 75 : "Player tank should take 25 damage";
    }
}