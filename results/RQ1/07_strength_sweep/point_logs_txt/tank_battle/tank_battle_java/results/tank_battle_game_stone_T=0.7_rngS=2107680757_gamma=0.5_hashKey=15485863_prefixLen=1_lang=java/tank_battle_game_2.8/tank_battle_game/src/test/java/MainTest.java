/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be initialized";
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Test that we can access game components through getters
        // These assertions verify the integrity of the game object structure
        assert game.getPlayer().getX() >= 0 : "Player X coordinate should be non-negative";
        assert game.getPlayer().getY() >= 0 : "Player Y coordinate should be non-negative";
        assert game.getPlayer().getHealth() > 0 : "Player health should be positive";
        
        // Test the initial state of enemies
        assert game.getEnemies().length == 3 : "There should be exactly 3 enemies";
        for (Tank enemy : game.getEnemies()) {
            assert enemy != null : "Each enemy should be initialized";
            assert enemy.getX() >= 0 : "Enemy X coordinate should be non-negative";
            assert enemy.getY() >= 0 : "Enemy Y coordinate should be non-negative";
            assert enemy.getHealth() > 0 : "Enemy health should be positive";
        }
        
        // Test the initial state of bullets
        assert game.getBullets().length == 0 : "Initially there should be no bullets";
        
        // Test the map boundaries
        assert game.getMap().getBoundaries() != null : "Map boundaries should be accessible";
        
        // Test the score board
        assert game.getScoreBoard().getScore() >= 0 : "Initial score should be non-negative";
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the core rule implementation.
     */
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(game.getPlayer().getX(), game.getPlayer().getY());
        
        // Add bullet to the game
        game.addBullet(bullet);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Perform collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the collision was detected and player health decreased
        assert game.getPlayer().getHealth() < 100 : "Player health should decrease after collision";
        
        // Verify that the bullet was removed from the game
        assert game.getBullets().length == 0 : "Bullet should be removed after collision";
        
        // Create an enemy tank and test collision with it
        Tank enemy = new Tank(100, 100);
        game.addEnemy(enemy);
        
        // Create a bullet that hits the enemy
        Bullet enemyBullet = new Bullet(enemy.getX(), enemy.getY());
        game.addBullet(enemyBullet);
        
        // Perform collision detection again
        collisionDetector.detectCollisions(game);
        
        // Verify that the enemy health decreased and score increased
        assert enemy.getHealth() < 100 : "Enemy health should decrease after collision";
        assert game.getScoreBoard().getScore() > 0 : "Score should increase after enemy hit";
    }

    /**
     * Tests the core game loop functionality by verifying
     * that basic game operations can execute without throwing exceptions.
     */
    public void testCoreGameOperations() {
        // Create a game instance
        Game game = new Game();
        
        // Test movement
        Tank player = game.getPlayer();
        int originalX = player.getX();
        int originalY = player.getY();
        
        // Move the player tank
        player.move();
        
        // Verify movement occurred
        assert player.getX() > originalX : "Player should have moved right";
        
        // Test firing
        Bullet bullet = player.fire();
        assert bullet != null : "Player should be able to fire a bullet";
        
        // Test adding bullet
        game.addBullet(bullet);
        assert game.getBullets().length == 1 : "Should have one bullet after firing";
        
        // Test bullet movement
        int bulletOriginalX = bullet.getX();
        bullet.move();
        assert bullet.getX() > bulletOriginalX : "Bullet should have moved right";
        
        // Test score updates
        ScoreBoard scoreBoard = game.getScoreBoard();
        int originalScore = scoreBoard.getScore();
        
        // Update score manually
        scoreBoard.updateScore(10);
        assert scoreBoard.getScore() == originalScore + 10 : "Score should increase correctly";
        
        // Test collision detection with a simple scenario
        CollisionDetector cd = game.getCollisionDetector();
        assert cd != null : "Collision detector should be available";
    }
}