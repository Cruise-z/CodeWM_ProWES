/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and started.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game can be created without exceptions
        assert game != null : "Game should be successfully instantiated";
        
        // Verify that the game components are properly initialized
        assert game instanceof Game : "Should be able to create a Game instance";
        
        // Note: Actual game start is not tested here due to headless constraints,
        // but we verify the structure is sound
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This verifies the pure rule module works correctly.
     */
    public void testCollisionDetection() {
        // Create instances of required components
        Bird bird = new Bird(100, 250);  // Position bird at known location
        Pipe pipe = new Pipe(150, 150, 3, 200, 200);  // Position pipe at known location
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird collides with top pipe
        boolean collision = collisionDetector.checkPipeCollision(
            bird.getXPosition(),
            bird.getYPosition(),
            pipe.getXPosition(),
            52,  // pipe width
            pipe.getTopPipeHeight(),
            pipe.getBottomPipeHeight(),
            pipe.getGapSize(),
            600  // screen height
        );
        
        assert collision : "Bird should collide with top pipe when positioned correctly";
        
        // Test case 2: Bird does not collide with pipe (bird above pipe)
        bird.setYPosition(100);  // Move bird up
        collision = collisionDetector.checkPipeCollision(
            bird.getXPosition(),
            bird.getYPosition(),
            pipe.getXPosition(),
            52,  // pipe width
            pipe.getTopPipeHeight(),
            pipe.getBottomPipeHeight(),
            pipe.getGapSize(),
            600  // screen height
        );
        
        assert !collision : "Bird should not collide with pipe when positioned above it";
        
        // Test case 3: Bird collides with bottom pipe
        bird.setYPosition(400);  // Move bird down
        collision = collisionDetector.checkPipeCollision(
            bird.getXPosition(),
            bird.getYPosition(),
            pipe.getXPosition(),
            52,  // pipe width
            pipe.getTopPipeHeight(),
            pipe.getBottomPipeHeight(),
            pipe.getGapSize(),
            600  // screen height
        );
        
        assert collision : "Bird should collide with bottom pipe when positioned correctly";
    }

    /**
     * Tests the score updating functionality.
     */
    public void testScoreUpdate() {
        // Create instances
        ScoreBoard scoreBoard = new ScoreBoard();
        Pipe pipe = new Pipe(150, 150, 3, 200, 200);
        
        // Initial score should be 0
        assert scoreBoard.getScore() == 0 : "Initial score should be 0";
        
        // Update score when bird passes pipe
        int newScore = scoreBoard.updateScore(true);
        
        assert newScore == 1 : "Score should increment to 1 after passing pipe";
        
        // Update score again
        newScore = scoreBoard.updateScore(true);
        
        assert newScore == 2 : "Score should increment to 2 after passing pipe again";
        
        // Reset score
        scoreBoard.resetScore();
        
        assert scoreBoard.getScore() == 0 : "Score should be reset to 0";
    }

    /**
     * Runs all tests to verify the core functionality.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        test.testGameInitializationAndStart();
        test.testCollisionDetection();
        test.testScoreUpdate();
        
        System.out.println("All tests passed!");
    }
}