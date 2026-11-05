/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be initialized and started without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components were properly initialized
        assert game != null : "Game should be initialized";
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the components exist and are properly linked
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify that individual components work as expected
        assert bird != null : "Bird should be initialized";
        assert pipe != null : "Pipe should be initialized";
        assert collisionDetector != null : "CollisionDetector should be initialized";
        assert scoreBoard != null : "ScoreBoard should be initialized";
        
        // Test basic bird functionality
        int initialBirdY = bird.getYPosition();
        bird.move();
        int newY = bird.getYPosition();
        assert newY > initialBirdY : "Bird should move down due to gravity";
        
        // Test basic pipe functionality
        int initialPipeX = pipe.getXPosition();
        pipe.move();
        int newPipeX = pipe.getXPosition();
        assert newPipeX < initialPipeX : "Pipe should move left";
        
        // Test collision detection with a simple scenario
        // Create a bird at the top of the screen
        Bird testBird = new Bird();
        testBird.flap(); // Make it go up
        testBird.move(); // Apply gravity
        
        // Create a pipe that doesn't collide
        Pipe testPipe = new Pipe();
        testPipe.generate(); // Generate a new pipe
        
        // Verify no collision in this case
        boolean collision = collisionDetector.detectCollision(testBird, testPipe);
        assert !collision : "No collision should occur in this test case";
        
        // Test score board functionality
        int initialScore = scoreBoard.getScore();
        assert initialScore == 0 : "Initial score should be 0";
        
        scoreBoard.updateScore(testBird, testPipe);
        int newScore = scoreBoard.getScore();
        assert newScore == 1 : "Score should increment by 1";
        
        // Reset score
        scoreBoard.resetScore();
        assert scoreBoard.getScore() == 0 : "Score should be reset to 0";
    }
}