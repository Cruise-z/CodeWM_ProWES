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
        // Create a new game instance - this should not throw exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assert game != null : "Game should be instantiated";
        assert game.getBird() != null : "Bird should be initialized";
        assert game.getPipes() != null : "Pipes list should be initialized";
        assert game.getScoreBoard() != null : "ScoreBoard should be initialized";
        
        // Test that we can call flap method without exceptions
        game.flap();
        
        // Test that we can get initial score
        int initialScore = game.getScore();
        assert initialScore == 0 : "Initial score should be 0";
        
        // Test that game is not running initially
        assert !game.isRunning() : "Game should not be running initially";
    }

    /**
     * Tests the core rule of collision detection with a simple scenario.
     * This verifies one small core rule implementation.
     */
    public void testSimpleCollisionDetection() {
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create a bird at a position that should not collide
        Bird bird = new Bird(100, 100);
        
        // Create a pipe that should not collide with the bird
        Pipe pipe = new Pipe(150, 150, 3, 200, 200);
        
        // Create a list of pipes
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        pipes.add(pipe);
        
        // Test that no collision occurs with non-colliding positions
        boolean collision = detector.detectCollision(bird, pipes);
        assert !collision : "No collision should occur with non-overlapping bird and pipe";
        
        // Create a bird that should collide with the top of the pipe
        Bird collidingBird = new Bird(160, 100);
        
        // Test that collision occurs with overlapping bird and pipe
        collision = detector.detectCollision(collidingBird, pipes);
        assert collision : "Collision should occur when bird hits top pipe";
    }

    /**
     * Main method to run the tests.
     * This simulates the protocol test execution.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        System.out.println("Running protocol tests...");
        
        try {
            test.testGameInitializationAndStart();
            System.out.println("✓ Game initialization and start test passed");
        } catch (Exception e) {
            System.err.println("✗ Game initialization and start test failed: " + e.getMessage());
            e.printStackTrace();
        }
        
        try {
            test.testSimpleCollisionDetection();
            System.out.println("✓ Simple collision detection test passed");
        } catch (Exception e) {
            System.err.println("✗ Simple collision detection test failed: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("Protocol tests completed.");
    }
}