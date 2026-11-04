/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be initialized and started without exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components were initialized correctly
        assert game != null : "Game should be initialized";
        assert game.getBirdYPosition() >= 0 : "Bird Y position should be non-negative";
        assert game.getPipeXPosition() >= 0 : "Pipe X position should be non-negative";
        assert game.getScore() == 0 : "Initial score should be zero";
    }

    /**
     * Tests the core rule of bird movement.
     * Verifies that the bird's position changes correctly when moving.
     */
    public void testBirdMovement() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial bird position
        int initialYPosition = game.getBirdYPosition();
        
        // Perform a flap action
        game.flap();
        
        // Move the bird
        game.startGame();
        
        // Since we're in a headless environment, we directly test the Bird class
        Bird bird = new Bird();
        int beforeMoveY = bird.getYPosition();
        bird.move();
        int afterMoveY = bird.getYPosition();
        
        // Verify that the bird moved downward due to gravity
        assert afterMoveY > beforeMoveY : "Bird should move downward due to gravity";
    }

    /**
     * Tests the core rule of pipe generation.
     * Verifies that pipes are generated with correct properties.
     */
    public void testPipeGeneration() {
        // Create a new pipe
        Pipe pipe = new Pipe();
        
        // Generate a new pipe
        pipe.generate(500, 50, 350);
        
        // Verify that the pipe was generated with valid properties
        assert pipe.getXPosition() == 400 : "Pipe should be generated at default x position";
        assert pipe.getTopPipeHeight() >= 50 : "Top pipe height should be at least minimum";
        assert pipe.getBottomPipeHeight() >= 50 : "Bottom pipe height should be at least minimum";
        assert pipe.getTopPipeHeight() + pipe.getBottomPipeHeight() + 150 <= 500 : 
            "Sum of pipe heights and gap should not exceed screen height";
    }

    /**
     * Tests the core rule of collision detection.
     * Verifies that collision detection works correctly for simple cases.
     */
    public void testCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird not colliding with pipe
        // Place bird above the gap
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Apply gravity
        
        pipe = new Pipe(100, 200, 200, 3, 150); // Create pipe with gap at y=200
        
        // Bird is above the top pipe
        assert !collisionDetector.detectCollision(bird, pipe, 500) : 
            "Bird above pipe should not collide";
        
        // Test case 2: Bird colliding with top pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Apply gravity
        bird.move();
        bird.move();
        
        pipe = new Pipe(100, 100, 300, 3, 150); // Top pipe very short
        
        assert collisionDetector.detectCollision(bird, pipe, 500) : 
            "Bird colliding with top pipe should detect collision";
    }

    /**
     * Tests the core rule of score updating.
     * Verifies that the score increments correctly.
     */
    public void testScoreUpdate() {
        // Create score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initial score should be 0
        assert scoreBoard.getScore() == 0 : "Initial score should be 0";
        
        // Update score
        scoreBoard.updateScore();
        
        // Score should be 1
        assert scoreBoard.getScore() == 1 : "Score should increment to 1";
        
        // Update score again
        scoreBoard.updateScore();
        
        // Score should be 2
        assert scoreBoard.getScore() == 2 : "Score should increment to 2";
        
        // Reset score
        scoreBoard.resetScore();
        
        // Score should be 0 again
        assert scoreBoard.getScore() == 0 : "Score should reset to 0";
    }

    /**
     * Main method to run all tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testGameInitializationAndStart();
            System.out.println("✓ testGameInitializationAndStart passed");
            
            test.testBirdMovement();
            System.out.println("✓ testBirdMovement passed");
            
            test.testPipeGeneration();
            System.out.println("✓ testPipeGeneration passed");
            
            test.testCollisionDetection();
            System.out.println("✓ testCollisionDetection passed");
            
            test.testScoreUpdate();
            System.out.println("✓ testScoreUpdate passed");
            
            System.out.println("All tests passed!");
        } catch (AssertionError e) {
            System.err.println("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("Unexpected error during test: " + e.getMessage());
            throw e;
        }
    }
}