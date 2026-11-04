/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be initialized and started without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assert game != null : "Game should be initialized";
        
        // Verify that bird is initialized
        assert game.getClass().getDeclaredFields()[0].getType().equals(Bird.class) : "Bird should be initialized";
        
        // Verify that pipes list is initialized
        assert game.getClass().getDeclaredFields()[1].getType().equals(java.util.List.class) : "Pipes should be initialized";
        
        // Verify that collision detector is initialized
        assert game.getClass().getDeclaredFields()[2].getType().equals(CollisionDetector.class) : "CollisionDetector should be initialized";
        
        // Verify that score board is initialized
        assert game.getClass().getDeclaredFields()[3].getType().equals(ScoreBoard.class) : "ScoreBoard should be initialized";
    }

    /**
     * Tests the core rule of bird flapping.
     * This verifies one small core rule functionality.
     */
    public void testBirdFlapRule() {
        // Create a new bird instance
        Bird bird = new Bird();
        
        // Get initial y position
        int initialY = bird.getYPosition();
        
        // Make the bird flap
        bird.flap();
        
        // Get y position after flapping
        int newY = bird.getYPosition();
        
        // After flapping, the bird's y position should change (become smaller due to negative velocity)
        assert newY < initialY : "Bird should move upward after flapping";
        
        // Verify that x position remains unchanged
        assert bird.getXPosition() == 100 : "Bird x position should remain unchanged after flapping";
    }

    /**
     * Tests the core rule of pipe generation.
     * This verifies one small core rule functionality.
     */
    public void testPipeGenerationRule() {
        // Create a new pipe instance
        Pipe pipe = new Pipe();
        
        // Generate a new pipe with specific dimensions
        pipe.generate(50, 600);
        
        // Verify that the pipe was generated with valid heights
        assert pipe.getTopPipeHeight() > 0 : "Top pipe height should be positive";
        assert pipe.getBottomPipeHeight() > 0 : "Bottom pipe height should be positive";
        assert pipe.getTopPipeHeight() + pipe.getGapSize() + pipe.getBottomPipeHeight() == 600 : "Sum of pipe heights and gap should equal window height";
        
        // Verify that the pipe starts at the correct position
        assert pipe.getXPosition() == 400 : "Pipe should start at x=400 after generation";
        
        // Verify that the passed flag is reset
        assert !pipe.isPassed() : "Pipe should not be marked as passed initially";
    }

    /**
     * Tests the core rule of collision detection.
     * This verifies one small core rule functionality.
     */
    public void testCollisionDetectionRule() {
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create a bird at a safe position
        Bird bird = new Bird(100, 300);
        
        // Create a pipe with a gap that allows the bird to pass through
        Pipe pipe = new Pipe(200, 150, 3, 200, 250);
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Test collision detection - bird should not collide with the pipe in this case
        boolean collision = detector.detectCollision(bird, pipes);
        assert !collision : "Bird should not collide with pipe in this scenario";
        
        // Create a bird that would collide with the top pipe
        Bird collidingBird = new Bird(220, 100);
        
        // Test collision detection - bird should collide with the top pipe
        collision = detector.detectCollision(collidingBird, pipes);
        assert collision : "Bird should collide with top pipe when too close to top";
        
        // Create a bird that would collide with the bottom pipe
        Bird bottomCollidingBird = new Bird(220, 400);
        
        // Test collision detection - bird should collide with the bottom pipe
        collision = detector.detectCollision(bottomCollidingBird, pipes);
        assert collision : "Bird should collide with bottom pipe when too close to bottom";
    }

    /**
     * Tests the core rule of score updating.
     * This verifies one small core rule functionality.
     */
    public void testScoreUpdateRule() {
        // Create a score board
        ScoreBoard scoreboard = new ScoreBoard();
        
        // Get initial score
        int initialScore = scoreboard.getScore();
        assert initialScore == 0 : "Initial score should be 0";
        
        // Update score
        int newScore = scoreboard.updateScore();
        
        // Verify score increased by one
        assert newScore == 1 : "Score should increment by 1";
        
        // Get current score
        int currentScore = scoreboard.getScore();
        assert currentScore == 1 : "Current score should be 1";
        
        // Update score again
        scoreboard.updateScore();
        
        // Verify score increased by another one
        assert scoreboard.getScore() == 2 : "Score should be 2 after second update";
        
        // Reset score
        scoreboard.resetScore();
        
        // Verify score is back to zero
        assert scoreboard.getScore() == 0 : "Score should be reset to 0";
    }

    /**
     * Main method to run all tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run all tests
        test.testGameInitializationAndStart();
        test.testBirdFlapRule();
        test.testPipeGenerationRule();
        test.testCollisionDetectionRule();
        test.testScoreUpdateRule();
        
        System.out.println("All tests passed!");
    }
}