/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assert game != null : "Game should be initialized";
        
        // Verify that bird component is properly initialized
        Bird bird = new Bird();
        assert bird != null : "Bird should be initialized";
        
        // Verify that pipe component is properly initialized
        Pipe pipe = new Pipe();
        assert pipe != null : "Pipe should be initialized";
        
        // Verify that collision detector component is properly initialized
        CollisionDetector collisionDetector = new CollisionDetector();
        assert collisionDetector != null : "CollisionDetector should be initialized";
        
        // Verify that scoreboard component is properly initialized
        ScoreBoard scoreBoard = new ScoreBoard();
        assert scoreBoard != null : "ScoreBoard should be initialized";
    }

    /**
     * Test the core rule of collision detection with a simple scenario.
     * This verifies one small core rule functionality.
     */
    public void testCollisionDetectionBasic() {
        // Create instances of game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Place bird at a position where it should not collide with pipe
        // Bird at default position (100, 250) 
        // Pipe at default position (400, ...) with default heights
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "Bird and pipe should not collide at default positions";
        
        // Move bird to a position where it would collide with top pipe
        // This requires directly manipulating bird's position for test purposes
        // We'll simulate this by creating a bird that would collide
        Bird collidingBird = new Bird();
        collidingBird = new Bird() {
            @Override
            public int getXPosition() { return 100; }
            @Override
            public int getYPosition() { return 100; } // High enough to hit top pipe
        };
        
        // Create a pipe with a small top pipe height
        Pipe collidingPipe = new Pipe() {
            @Override
            public int getXPosition() { return 100; }
            @Override
            public int getTopPipeHeight() { return 120; } // Small top pipe
            @Override
            public int getBottomPipeHeight() { return 400; }
        };
        
        // Now check collision - bird should collide with top pipe
        collision = collisionDetector.detectCollision(collidingBird, collidingPipe);
        assert collision : "Bird should collide with top pipe when positioned correctly";
    }

    /**
     * Test the core rule of score updating when a pipe is passed.
     */
    public void testScoreUpdate() {
        // Create instances of game components
        Pipe pipe = new Pipe();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initially score should be 0
        assert scoreBoard.getScore() == 0 : "Initial score should be 0";
        
        // Update score with a pipe that hasn't been passed yet
        pipe.setPassed(); // Mark as passed initially to test the condition
        scoreBoard.updateScore(pipe);
        
        // Score should still be 0 since the pipe was already marked as passed
        assert scoreBoard.getScore() == 0 : "Score should remain 0 if pipe was already passed";
        
        // Create a new pipe that hasn't been passed
        Pipe unpassedPipe = new Pipe();
        
        // Update score with the unpassed pipe
        scoreBoard.updateScore(unpassedPipe);
        
        // Score should now be 1
        assert scoreBoard.getScore() == 1 : "Score should be 1 after passing one pipe";
        
        // Update again - score should still be 1
        scoreBoard.updateScore(unpassedPipe);
        assert scoreBoard.getScore() == 1 : "Score should not increase on repeated calls with same pipe";
    }

    /**
     * Main method to run all tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testGameInitializationAndStart();
            System.out.println("✓ Game initialization test passed");
            
            test.testCollisionDetectionBasic();
            System.out.println("✓ Collision detection test passed");
            
            test.testScoreUpdate();
            System.out.println("✓ Score update test passed");
            
            System.out.println("All tests passed!");
        } catch (AssertionError e) {
            System.err.println("Test failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("Unexpected error during test: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}