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
        
        // Test map boundaries
        assert game.getMap().getBoundaries() != null : "Map boundaries should be accessible";
        assert game.getMap().getBoundaries().getWidth() > 0 : "Map width should be positive";
        assert game.getMap().getBoundaries().getHeight() > 0 : "Map height should be positive";
        
        // Test score board initialization
        assert game.getScoreBoard().getScore() == 0 : "Initial score should be zero";
    }

    /**
     * Tests one small core rule: bullet movement.
     * This verifies the core functionality of bullet movement.
     */
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assert bullet.getX() == 100 : "Bullet should start at x=100";
        assert bullet.getY() == 100 : "Bullet should start at y=100";
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position
        assert bullet.getX() == 105 : "After moving, bullet should be at x=105";
        assert bullet.getY() == 100 : "After moving, bullet should still be at y=100";
        
        // Move the bullet again
        bullet.move();
        
        // Verify second update
        assert bullet.getX() == 110 : "After second move, bullet should be at x=110";
        assert bullet.getY() == 100 : "After second move, bullet should still be at y=100";
    }

    /**
     * Tests one small core rule: tank movement.
     * This verifies the core functionality of tank movement.
     */
    public void testTankMovement() {
        // Create a tank at a specific position
        Tank tank = new Tank(50, 50);
        
        // Verify initial position
        assert tank.getX() == 50 : "Tank should start at x=50";
        assert tank.getY() == 50 : "Tank should start at y=50";
        
        // Move the tank
        tank.move();
        
        // Verify updated position
        assert tank.getX() == 51 : "After moving, tank should be at x=51";
        assert tank.getY() == 50 : "After moving, tank should still be at y=50";
        
        // Move the tank again
        tank.move();
        
        // Verify second update
        assert tank.getX() == 52 : "After second move, tank should be at x=52";
        assert tank.getY() == 50 : "After second move, tank should still be at y=50";
    }

    /**
     * Tests one small core rule: collision detection.
     * This verifies the core functionality of collision detection.
     */
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet that should collide with the player tank
        Bullet collidingBullet = new Bullet(100, 100);
        Tank playerTank = game.getPlayer();
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Since the player tank starts at (100, 100) and has size 50x50,
        // the bullet at (100, 100) should be inside the tank
        // This tests our collision detection logic
        boolean collision = collisionDetector.checkCollision(collidingBullet, playerTank);
        assert collision : "Bullet at same position as tank should be detected as colliding";
        
        // Create a bullet that should NOT collide with the player tank
        Bullet nonCollidingBullet = new Bullet(200, 200);
        collision = collisionDetector.checkCollision(nonCollidingBullet, playerTank);
        assert !collision : "Bullet at different position than tank should not be detected as colliding";
    }

    /**
     * Tests one small core rule: score updates.
     * This verifies the core functionality of score updates.
     */
    public void testScoreUpdates() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assert scoreBoard.getScore() == 0 : "Initial score should be zero";
        
        // Update score with points
        scoreBoard.updateScore(10);
        assert scoreBoard.getScore() == 10 : "Score should be 10 after adding 10 points";
        
        // Update score without specifying points (default behavior)
        scoreBoard.updateScore();
        assert scoreBoard.getScore() == 11 : "Score should be 11 after default update (adds 1)";
        
        // Update score again with points
        scoreBoard.updateScore(5);
        assert scoreBoard.getScore() == 16 : "Score should be 16 after adding 5 points";
    }

    /**
     * Runs all tests to verify the core functionality.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run individual tests
        test.testGameInitializationAndBasicRun();
        test.testBulletMovement();
        test.testTankMovement();
        test.testCollisionDetection();
        test.testScoreUpdates();
        
        System.out.println("All tests passed!");
    }
}