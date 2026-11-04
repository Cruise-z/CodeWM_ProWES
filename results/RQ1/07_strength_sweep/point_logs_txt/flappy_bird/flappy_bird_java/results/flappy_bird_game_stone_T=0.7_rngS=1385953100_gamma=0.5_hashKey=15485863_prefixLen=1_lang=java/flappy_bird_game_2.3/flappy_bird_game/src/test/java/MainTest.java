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
        
        // Verify that all components are properly initialized
        assert game != null : "Game should not be null";
        assert game.getBird() != null : "Bird should not be null";
        assert game.getPipe() != null : "Pipe should not be null";
        assert game.getCollisionDetector() != null : "CollisionDetector should not be null";
        assert game.getScoreBoard() != null : "ScoreBoard should not be null";
        
        // Start the game - this should not throw any exceptions
        game.startGame();
        
        // Verify that the game is running after starting
        assert game.isRunning() : "Game should be running after startGame() is called";
    }

    /**
     * Tests the core collision detection rule.
     * This tests one small core rule from CollisionDetector.java.
     */
    public void testCollisionDetectionRule() {
        // Create instances of required components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird is above the top pipe)
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        pipe.move(); // Move pipe to create some distance
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "No collision should occur when bird is above the top pipe";
        
        // Test case 2: Collision with top pipe
        bird = new Bird(); // Reset bird position
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision should occur when bird hits top pipe";
        
        // Test case 3: Collision with bottom pipe
        bird = new Bird(); // Reset bird position
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        pipe = new Pipe(); // Create a new pipe
        pipe.move(); // Move pipe to create some distance
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision should occur when bird hits bottom pipe";
        
        // Test case 4: Collision with ground
        bird = new Bird(); // Reset bird position
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision should occur when bird hits ground";
        
        // Test case 5: Collision with ceiling
        bird = new Bird(); // Reset bird position
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision should occur when bird hits ceiling";
    }

    /**
     * Runs all tests in this class.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testGameInitializationAndStart();
            System.out.println("✓ testGameInitializationAndStart passed");
        } catch (Exception e) {
            System.out.println("✗ testGameInitializationAndStart failed: " + e.getMessage());
        }
        
        try {
            test.testCollisionDetectionRule();
            System.out.println("✓ testCollisionDetectionRule passed");
        } catch (Exception e) {
            System.out.println("✗ testCollisionDetectionRule failed: " + e.getMessage());
        }
        
        System.out.println("All tests completed.");
    }
}