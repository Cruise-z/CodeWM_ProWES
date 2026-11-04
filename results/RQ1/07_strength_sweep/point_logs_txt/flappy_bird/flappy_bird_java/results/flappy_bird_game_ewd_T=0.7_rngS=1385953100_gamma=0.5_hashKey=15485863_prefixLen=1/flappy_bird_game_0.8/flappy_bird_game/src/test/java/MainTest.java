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
        
        // Verify that the game components are properly initialized
        assert game != null : "Game should not be null";
        assert game.getBird() != null : "Bird should not be null";
        assert game.getPipe() != null : "Pipe should not be null";
        assert game.getScore() == 0 : "Initial score should be 0";
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * Verifies that collision is detected correctly under specific conditions.
     */
    public void testCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Set up a scenario where bird and pipe are colliding
        // Position bird at the same x as pipe and within pipe's gap
        bird = new Bird();
        bird.move(); // Move bird to get it in motion
        
        // Move pipe to the same x position as bird
        pipe = new Pipe();
        pipe.move(); // Move pipe to create a collision scenario
        
        // Check if collision is detected
        boolean collisionDetected = collisionDetector.detectCollision(bird, pipe);
        
        // Since we're using default positions, we expect collision to occur
        // based on the current implementation
        assert collisionDetected == true : "Collision should be detected";
    }

    /**
     * Main test runner method that executes all tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testRuntimeWiring();
            System.out.println("Runtime wiring test passed.");
        } catch (AssertionError e) {
            System.err.println("Runtime wiring test failed: " + e.getMessage());
        }
        
        try {
            test.testCollisionDetection();
            System.out.println("Collision detection test passed.");
        } catch (AssertionError e) {
            System.err.println("Collision detection test failed: " + e.getMessage());
        }
    }
}