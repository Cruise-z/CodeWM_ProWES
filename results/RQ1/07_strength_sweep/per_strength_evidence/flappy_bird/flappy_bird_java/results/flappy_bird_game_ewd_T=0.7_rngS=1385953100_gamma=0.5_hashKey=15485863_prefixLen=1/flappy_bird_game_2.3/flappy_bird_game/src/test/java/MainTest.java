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
        
        // Verify that the game components were properly initialized
        assert game != null : "Game should be initialized";
        
        // Verify that the bird was initialized
        assert game.getBirdYPosition() >= 0 : "Bird should have a valid Y position";
        
        // Verify that the pipe was initialized
        assert game.getPipeXPosition() >= 0 : "Pipe should have a valid X position";
        
        // Verify that the score board was initialized
        assert game.getScore() >= 0 : "Score should be non-negative";
    }

    /**
     * Tests the core collision detection rule with a simple scenario.
     * This verifies one small core rule implementation.
     */
    public void testCollisionDetectionBasic() {
        // Create instances of required components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Set up a simple scenario where bird and pipe don't collide
        // Bird at position (100, 250), pipe at position (200, 0) with top pipe height 100
        bird = new Bird(); // Reset to default position
        pipe = new Pipe(200, 100, 300, 3, 150); // Pipe at x=200, top height 100, bottom height 300
        
        // Verify no collision in this setup
        boolean collision = collisionDetector.detectCollision(bird, pipe, 600);
        assert !collision : "Bird and pipe should not collide in this setup";
        
        // Now set up a scenario where they do collide
        // Move bird close to the pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Apply gravity once
        pipe = new Pipe(120, 100, 300, 3, 150); // Place pipe close to bird's original x position
        
        // Verify collision occurs
        collision = collisionDetector.detectCollision(bird, pipe, 600);
        assert collision : "Bird and pipe should collide when bird is within pipe's horizontal bounds and vertically intersecting";
    }

    /**
     * Runs all tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testGameInitializationAndStart();
            System.out.println("✓ testGameInitializationAndStart passed");
        } catch (AssertionError e) {
            System.out.println("✗ testGameInitializationAndStart failed: " + e.getMessage());
        }
        
        try {
            test.testCollisionDetectionBasic();
            System.out.println("✓ testCollisionDetectionBasic passed");
        } catch (AssertionError e) {
            System.out.println("✗ testCollisionDetectionBasic failed: " + e.getMessage());
        }
        
        System.out.println("All tests completed.");
    }
}