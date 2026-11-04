/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     * This is a smoke test to verify the core infrastructure works.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be instantiated";
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Verify that enemies are properly initialized
        Tank[] enemies = game.getEnemies();
        assert enemies.length == 5 : "Should have 5 enemy tanks";
        for (int i = 0; i < enemies.length; i++) {
            assert enemies[i] != null : "Enemy tank at index " + i + " should be initialized";
        }
        
        // Verify that bullets array is properly initialized
        Bullet[] bullets = game.getBullets();
        assert bullets.length == 100 : "Should have 100 bullet slots";
        
        // Verify that map boundaries are accessible
        assert game.getMap().getBoundaries() != null : "Map boundaries should be accessible";
        
        // Verify that score board is initialized correctly
        assert game.getScoreBoard().getScore() == 0 : "Initial score should be 0";
    }
    
    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic without requiring graphical rendering.
     */
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for collision testing
        Game game = new Game();
        Tank player = game.getPlayer();
        CollisionDetector detector = game.getCollisionDetector();
        
        // Move player tank to a known position
        player.move(); // Move once to ensure it's at a predictable location
        
        // Create a bullet that should collide with the player
        Bullet bullet = new Bullet(player.getX() - 5, player.getY()); // Position near player
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        detector.detectCollisions(game);
        
        // Verify that player took damage (health decreased)
        assert player.getHealth() == 90 : "Player health should decrease after collision";
        
        // Verify that the bullet was removed
        Bullet[] bullets = game.getBullets();
        boolean bulletRemoved = true;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assert bulletRemoved : "Bullet should be removed after collision";
    }
    
    /**
     * Main test runner method.
     * This method executes all tests in the class.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testGameInitializationAndBasicRun();
            System.out.println("✓ testGameInitializationAndBasicRun passed");
            
            test.testSimpleCollisionDetection();
            System.out.println("✓ testSimpleCollisionDetection passed");
            
            System.out.println("All tests passed!");
        } catch (AssertionError e) {
            System.err.println("Test failed: " + e.getMessage());
            throw e;
        }
    }
}