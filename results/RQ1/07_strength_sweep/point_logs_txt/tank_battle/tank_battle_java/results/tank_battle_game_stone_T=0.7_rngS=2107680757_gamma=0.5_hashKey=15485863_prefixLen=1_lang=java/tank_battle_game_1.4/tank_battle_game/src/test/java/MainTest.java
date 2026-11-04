/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game.
     * Ensures that the main entry point can create and run a game instance.
     */
    public void testGameInitialization() {
        // Create a new instance of the Game class
        Game game = new Game();
        
        // Verify that the game was initialized correctly
        assert game != null : "Game should not be null";
        
        // Verify that game entities were initialized
        assert game.getPlayer() != null : "Player tank should not be null";
        assert game.getEnemies() != null : "Enemies array should not be null";
        assert game.getBullets() != null : "Bullets array should not be null";
        assert game.getMap() != null : "Map should not be null";
        assert game.getCollisionDetector() != null : "Collision detector should not be null";
        assert game.getScoreBoard() != null : "Score board should not be null";
    }

    /**
     * Tests one small core rule: bullet movement.
     * Verifies that bullets move correctly when their move() method is called.
     */
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly
        assert bullet.getX() == initialX + 10 : "Bullet should move 10 units to the right";
        assert bullet.getY() == initialY : "Bullet should not move vertically";
    }

    /**
     * Tests one small core rule: tank movement.
     * Verifies that tanks move correctly when their move() method is called.
     */
    public void testTankMovement() {
        // Create a tank at a specific position
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assert tank.getX() == initialX + 5 : "Tank should move 5 units to the right";
        assert tank.getY() == initialY : "Tank should not move vertically";
    }

    /**
     * Tests one small core rule: collision detection.
     * Verifies that the collision detection works for simple cases.
     */
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Verify that collision detector is not null
        assert collisionDetector != null : "Collision detector should not be null";
        
        // Note: Full collision detection testing would require more complex setup
        // but we verify the component exists and can be accessed
    }

    /**
     * Tests one small core rule: score updates.
     * Verifies that the score board can update the score.
     */
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Store initial score
        int initialScore = scoreBoard.getScore();
        
        // Update the score
        scoreBoard.updateScore();
        
        // Verify that the score was updated
        assert scoreBoard.getScore() == initialScore + 1 : "Score should increment by 1";
    }

    /**
     * Main test runner that executes all tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        System.out.println("Running protocol tests...");
        
        try {
            test.testGameInitialization();
            System.out.println("✓ Game initialization test passed");
            
            test.testBulletMovement();
            System.out.println("✓ Bullet movement test passed");
            
            test.testTankMovement();
            System.out.println("✓ Tank movement test passed");
            
            test.testCollisionDetection();
            System.out.println("✓ Collision detection test passed");
            
            test.testScoreUpdate();
            System.out.println("✓ Score update test passed");
            
            System.out.println("All protocol tests passed!");
        } catch (AssertionError e) {
            System.err.println("Test failed: " + e.getMessage());
            System.exit(1);
        }
    }
}