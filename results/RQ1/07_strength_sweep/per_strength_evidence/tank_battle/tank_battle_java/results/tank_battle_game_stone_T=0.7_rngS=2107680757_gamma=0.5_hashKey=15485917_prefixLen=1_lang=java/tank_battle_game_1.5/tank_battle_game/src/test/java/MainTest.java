/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be initialized";
        
        // Verify that player tank is created
        assert game.getPlayer() != null : "Player tank should be initialized";
        
        // Verify that enemies are created
        assert game.getEnemies() != null : "Enemy tanks should be initialized";
        assert game.getEnemies().length == 3 : "Should have 3 enemy tanks";
        
        // Verify that map is created
        assert game.getMap() != null : "Map should be initialized";
        
        // Verify that collision detector is created
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        
        // Verify that score board is created
        assert game.getScoreBoard() != null : "Score board should be initialized";
    }

    /**
     * Test basic collision detection functionality.
     * This verifies one small core rule.
     */
    public void testBasicCollisionDetection() {
        // Create test entities
        Tank player = new Tank(100, 100);
        Tank enemy = new Tank(120, 120);
        Bullet bullet = new Bullet(110, 110);
        Map map = new Map(800, 600);
        
        // Create collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create bullet array with our test bullet
        Bullet[] bullets = {bullet};
        Tank[] enemies = {enemy};
        
        // Test collision detection
        detector.detectCollisions(bullets, enemies, player, map);
        
        // Verify that the bullet was removed due to collision
        assert bullets.length == 1 : "Bullet array should still have one element";
        assert bullets[0] == null || bullets[0] != bullet : "Bullet should be removed after collision";
    }

    /**
     * Test basic score update functionality.
     * This verifies one small core rule.
     */
    public void testBasicScoreUpdate() {
        // Create score board
        ScoreBoard scoreboard = new ScoreBoard();
        
        // Verify initial score
        assert scoreboard.getScore() == 0 : "Initial score should be 0";
        
        // Update score
        scoreboard.updateScore();
        
        // Verify score was updated
        assert scoreboard.getScore() == 10 : "Score should be 10 after update";
        
        // Reset score
        scoreboard.resetScore();
        
        // Verify score was reset
        assert scoreboard.getScore() == 0 : "Score should be 0 after reset";
    }

    /**
     * Test tank movement functionality.
     * This verifies one small core rule.
     */
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify tank moved correctly
        assert tank.getX() == initialX + 5 : "Tank X position should increase by 5";
        assert tank.getY() == initialY : "Tank Y position should remain the same";
    }

    /**
     * Test bullet movement functionality.
     * This verifies one small core rule.
     */
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly
        assert bullet.getX() == initialX : "Bullet X position should remain the same";
        assert bullet.getY() == initialY - 10 : "Bullet Y position should decrease by 10";
    }
}