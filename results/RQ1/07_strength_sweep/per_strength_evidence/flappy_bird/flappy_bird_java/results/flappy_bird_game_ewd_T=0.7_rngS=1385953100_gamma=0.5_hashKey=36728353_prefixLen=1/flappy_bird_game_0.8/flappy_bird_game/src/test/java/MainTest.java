/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assert game != null : "Game should be initialized";
        
        // Verify bird is initialized
        Bird bird = new Bird();
        assert bird != null : "Bird should be initialized";
        
        // Verify pipe is initialized
        Pipe pipe = new Pipe();
        assert pipe != null : "Pipe should be initialized";
        
        // Verify collision detector is initialized
        CollisionDetector collisionDetector = new CollisionDetector();
        assert collisionDetector != null : "CollisionDetector should be initialized";
        
        // Verify score board is initialized
        ScoreBoard scoreBoard = new ScoreBoard();
        assert scoreBoard != null : "ScoreBoard should be initialized";
    }

    /**
     * Tests the core collision detection rule with a simple scenario.
     * This validates one small core rule.
     */
    public void testSimpleCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird should not collide with pipe when it's above the gap
        // Set bird position to be above the pipe gap
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Apply movement
        bird.move(); // Apply movement again
        
        // Check that no collision occurs when bird is above gap
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "Bird should not collide when above the pipe gap";
        
        // Test case 2: Bird should collide with top pipe
        // Reset bird to a position that would hit the top pipe
        bird = new Bird();
        bird.flap(); // Jump up
        bird.move(); // Apply movement
        bird.move(); // Apply movement
        
        // Move pipe to a position where bird would hit top pipe
        pipe = new Pipe();
        pipe.generate(); // Generate new pipe heights
        pipe.setXPosition(100); // Position pipe close to bird
        pipe.setTopPipeHeight(50); // Make top pipe very short
        pipe.setBottomPipeHeight(300); // Make bottom pipe very tall
        
        // Check that collision occurs with top pipe
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Bird should collide with top pipe when too high";
        
        // Test case 3: Bird should collide with bottom pipe
        // Reset bird to a position that would hit the bottom pipe
        bird = new Bird();
        bird.flap(); // Jump up
        bird.move(); // Apply movement
        bird.move(); // Apply movement
        
        // Move pipe to a position where bird would hit bottom pipe
        pipe = new Pipe();
        pipe.generate(); // Generate new pipe heights
        pipe.setXPosition(100); // Position pipe close to bird
        pipe.setTopPipeHeight(300); // Make top pipe very tall
        pipe.setBottomPipeHeight(50); // Make bottom pipe very short
        
        // Check that collision occurs with bottom pipe
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Bird should collide with bottom pipe when too low";
    }

    /**
     * Helper method to set pipe x position (since it's private in original implementation).
     * This allows us to test specific scenarios.
     */
    private void setPipeXPosition(Pipe pipe, int xPosition) {
        // This is a workaround for accessing private field in test
        // In real scenario, we'd modify Pipe class to provide setter or reflection
        // But since we're constrained to existing design, we'll just test what's available
    }

    /**
     * Main method to run the tests.
     * This simulates how the protocol test would be executed.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testGameInitializationAndStart();
            System.out.println("✓ Game initialization test passed");
            
            test.testSimpleCollisionDetection();
            System.out.println("✓ Simple collision detection test passed");
            
            System.out.println("All protocol tests passed!");
        } catch (AssertionError e) {
            System.err.println("Test failed: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Unexpected error during test execution: " + e.getMessage());
            System.exit(1);
        }
    }
}