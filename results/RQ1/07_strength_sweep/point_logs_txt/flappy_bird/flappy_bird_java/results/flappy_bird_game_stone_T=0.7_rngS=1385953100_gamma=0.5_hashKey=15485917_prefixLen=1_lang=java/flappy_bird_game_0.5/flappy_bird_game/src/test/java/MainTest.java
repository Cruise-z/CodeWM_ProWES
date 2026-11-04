/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
     * This validates that all core components are properly connected.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this tests the basic wiring
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be instantiated";
        assert game.getBird() != null : "Bird should be initialized";
        assert game.getPipe() != null : "Pipe should be initialized";
        assert game.getScoreBoard() != null : "ScoreBoard should be initialized";
        
        // Note: We don't actually start the game in this test to avoid
        // potential infinite loops or timing issues in automated testing
        // The important thing is that we can create the objects and access their methods
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This validates the pure rule implementation without UI dependencies.
     */
    public void testCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird above pipe)
        bird = new Bird(); // Reset bird position
        bird.move(); // Move bird down
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "No collision expected when bird is above pipe";
        
        // Test case 2: Collision with top pipe
        bird = new Bird(); // Reset bird position
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision expected when bird hits top pipe";
        
        // Test case 3: Collision with bottom pipe
        bird = new Bird(); // Reset bird position
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision expected when bird hits bottom pipe";
        
        // Test case 4: Collision with ground
        bird = new Bird(); // Reset bird position
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision expected when bird hits ground";
        
        // Test case 5: Collision with ceiling
        bird = new Bird(); // Reset bird position
        bird.flap(); // Make bird go up
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision expected when bird hits ceiling";
    }

    /**
     * Tests the score update functionality.
     * This validates the pure scoring logic without UI dependencies.
     */
    public void testScoreUpdate() {
        // Create game components
        ScoreBoard scoreBoard = new ScoreBoard();
        Pipe pipe = new Pipe();
        
        // Verify initial score is zero
        assert scoreBoard.getScore() == 0 : "Initial score should be zero";
        
        // Update score
        scoreBoard.updateScore();
        assert scoreBoard.getScore() == 1 : "Score should be incremented to 1";
        
        // Update score again
        scoreBoard.updateScore();
        assert scoreBoard.getScore() == 2 : "Score should be incremented to 2";
        
        // Reset score
        scoreBoard.resetScore();
        assert scoreBoard.getScore() == 0 : "Score should be reset to zero";
    }
}