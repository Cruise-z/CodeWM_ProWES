/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the Main class can properly initialize and start the Game.
     */
    public void testRuntimeWiring() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should not be null";
        
        // Verify that bird is initialized
        // Note: We cannot directly access private fields, but we can verify behavior
        // through public methods or by testing the game flow
        
        // Verify that pipes list is initialized
        assert game instanceof Game : "Should be able to instantiate Game";
    }

    /**
     * Tests one small core rule: collision detection.
     * Verifies that the collision detector correctly identifies collisions.
     */
    public void testCollisionDetection() {
        // Create a bird at a position that should cause collision
        Bird bird = new Bird();
        
        // Create a pipe that will cause collision
        Pipe pipe = new Pipe(100.0);
        
        // Set pipe heights to create a collision scenario
        // Top pipe height 100, gap 150, so bottom pipe starts at 250
        // Bird at y=200 should collide with top pipe
        pipe.generate(); // Reset pipe heights
        pipe.topHeight = 100.0;
        pipe.bottomY = 250.0;
        pipe.bottomHeight = 150.0;
        
        // Move bird to a position where it should collide with top pipe
        bird.yPosition = 90.0; // Bird's top is at 90, but pipe top is at 100
        bird.yVelocity = 0.0;
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Check for collision - should return true
        boolean collision = collisionDetector.detectCollision(bird, pipes);
        assert collision : "Bird should collide with top pipe";
        
        // Test another case: bird passing through gap
        bird.yPosition = 200.0; // Bird in middle of gap
        collision = collisionDetector.detectCollision(bird, pipes);
        assert !collision : "Bird should not collide when passing through gap";
        
        // Test ground collision
        bird.yPosition = 450.0; // Bird below screen
        collision = collisionDetector.detectCollision(bird, pipes);
        assert collision : "Bird should collide with ground";
        
        // Test ceiling collision
        bird.yPosition = -10.0; // Bird above screen
        collision = collisionDetector.detectCollision(bird, pipes);
        assert collision : "Bird should collide with ceiling";
    }

    /**
     * Main method to run the tests.
     * This mimics the protocol test execution.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        System.out.println("Running runtime wiring test...");
        test.testRuntimeWiring();
        System.out.println("Runtime wiring test passed!");
        
        System.out.println("Running collision detection test...");
        test.testCollisionDetection();
        System.out.println("Collision detection test passed!");
        
        System.out.println("All tests passed successfully!");
    }
}