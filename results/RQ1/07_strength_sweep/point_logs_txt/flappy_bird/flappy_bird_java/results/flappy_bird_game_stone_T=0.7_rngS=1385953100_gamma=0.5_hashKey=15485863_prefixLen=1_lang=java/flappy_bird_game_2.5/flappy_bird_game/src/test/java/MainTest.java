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
        
        // Test case 1: No collision (bird above top pipe)
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        bird.move(); // Move bird down
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "No collision expected when bird is above top pipe";
        
        // Test case 2: Collision with top pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        bird.move(); // Move bird down
        bird.move(); // Move bird down again
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision expected when bird hits top pipe";
        
        // Test case 3: Collision with bottom pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        bird.move(); // Move bird down
        bird.move(); // Move bird down again
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision expected when bird hits bottom pipe";
        
        // Test case 4: Collision with ground
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        bird.move(); // Move bird down multiple times to reach ground
        bird.move();
        bird.move();
        bird.move();
        bird.move();
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision expected when bird hits ground";
    }
}