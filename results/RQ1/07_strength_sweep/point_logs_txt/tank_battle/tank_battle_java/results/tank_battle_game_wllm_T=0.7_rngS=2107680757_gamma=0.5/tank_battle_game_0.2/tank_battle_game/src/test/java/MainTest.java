/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks array should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Test that the game can be run (this will not actually run the full loop
        // due to the game state being stopped, but it should not throw exceptions)
        try {
            // We don't actually call run() here since it would enter an infinite loop
            // Instead, we verify the setup is correct
            assert game.getPlayer().getX() >= 0 : "Player X coordinate should be valid";
            assert game.getPlayer().getY() >= 0 : "Player Y coordinate should be valid";
            assert game.getPlayer().getHealth() > 0 : "Player health should be valid";
            
            // Verify enemy tanks are positioned correctly
            for (Tank enemy : game.getEnemies()) {
                if (enemy != null) {
                    assert enemy.getX() >= 0 : "Enemy X coordinate should be valid";
                    assert enemy.getY() >= 0 : "Enemy Y coordinate should be valid";
                    assert enemy.getHealth() > 0 : "Enemy health should be valid";
                }
            }
            
            // Verify map boundaries
            assert game.getMap().getWidth() > 0 : "Map width should be positive";
            assert game.getMap().getHeight() > 0 : "Map height should be positive";
            
            // Verify score board starts at zero
            assert game.getScoreBoard().getScore() == 0 : "Score should start at zero";
            
        } catch (Exception e) {
            assert false : "Game initialization and basic verification should not throw exceptions: " + e.getMessage();
        }
    }

    /**
     * Tests one small core rule: collision detection between tank and bullet.
     * This verifies the collision detection logic works as expected.
     */
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a tank at position (100, 100)
        Tank testTank = new Tank(100, 100);
        
        // Create a bullet at the same position (should collide)
        Bullet collidingBullet = new Bullet(100, 100);
        
        // Create a bullet at a different position (should not collide)
        Bullet nonCollidingBullet = new Bullet(200, 200);
        
        // Add bullets to the game
        Bullet[] bullets = {collidingBullet, nonCollidingBullet};
        game.setBullets(bullets);
        
        // Test collision detection with the colliding bullet
        // We need to manually call collision detection to test it
        CollisionDetector detector = game.getCollisionDetector();
        
        // Before collision, tank should have full health
        int initialHealth = testTank.getHealth();
        
        // Manually test collision detection logic
        boolean isColliding = detector.isColliding(testTank, collidingBullet);
        assert isColliding : "Tank and bullet at same position should collide";
        
        // Test non-colliding case
        boolean isNotColliding = detector.isColliding(testTank, nonCollidingBullet);
        assert !isNotColliding : "Tank and bullet at different positions should not collide";
        
        // Test removal of collided bullet (this tests the removeNullBullets functionality)
        // We directly test the removeNullBullets method
        Bullet[] testBullets = {collidingBullet, null, nonCollidingBullet};
        Bullet[] cleanedBullets = detector.removeNullBullets(testBullets);
        
        assert cleanedBullets.length == 2 : "Should have 2 bullets after removing nulls";
        assert cleanedBullets[0] == collidingBullet : "First bullet should be the colliding one";
        assert cleanedBullets[1] == nonCollidingBullet : "Second bullet should be the non-colliding one";
    }
}