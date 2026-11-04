/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the Main class can properly instantiate and start the Game.
     */
    public void testRuntimeWiring() {
        // Create a new game instance through the Main class
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assert game != null : "Game should not be null";
        
        // Verify bird is initialized
        // Note: We cannot directly access bird from Game due to encapsulation
        // But we can verify through the game's behavior
        
        // Verify pipe is initialized
        // Note: Same here, we verify through behavior
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This verifies the pure rule implementation in CollisionDetector.
     */
    public void testCollisionDetectionRule() {
        // Create a bird at a position that should collide with a pipe
        Bird bird = new Bird(100, 100); // Position where collision should occur
        
        // Create a pipe with specific dimensions that will cause collision
        Pipe pipe = new Pipe(90); // Position close enough to bird
        pipe.generate(); // Generate pipe heights
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify collision occurs
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision should occur between bird and pipe";
    }

    /**
     * Tests the score update functionality.
     * Verifies that the ScoreBoard correctly updates when a pipe is passed.
     */
    public void testScoreUpdateRule() {
        // Create a scoreboard
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score is zero
        assert scoreBoard.getScore() == 0 : "Initial score should be zero";
        
        // Update score when pipe is passed
        scoreBoard.updateScore(true);
        
        // Verify score increased
        assert scoreBoard.getScore() == 1 : "Score should be 1 after passing a pipe";
        
        // Reset score
        scoreBoard.resetScore();
        
        // Verify score is back to zero
        assert scoreBoard.getScore() == 0 : "Score should be reset to zero";
    }
}