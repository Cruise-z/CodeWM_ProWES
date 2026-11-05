/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the main game classes can be instantiated and linked properly.
     */
    public void testRuntimeWiring() {
        // Create instances of all core game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        Game game = new Game();
        
        // Verify that each component was created successfully
        assert bird != null : "Bird should be instantiated";
        assert pipe != null : "Pipe should be instantiated";
        assert collisionDetector != null : "CollisionDetector should be instantiated";
        assert scoreBoard != null : "ScoreBoard should be instantiated";
        assert game != null : "Game should be instantiated";
        
        // Verify that the game can access its components
        assert game.getBird() != null : "Game should have a valid bird reference";
        assert game.getPipe() != null : "Game should have a valid pipe reference";
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This validates the pure rule implementation without UI dependencies.
     */
    public void testCollisionDetectionRule() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird above pipe)
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        // Set bird to be above the top pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "Bird should not collide when above pipe";
        
        // Test case 2: Collision with top pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.flap(); // Make bird go up again
        bird.flap(); // Make bird go up again
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Bird should collide with top pipe when close enough";
        
        // Test case 3: Collision with bottom pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.flap(); // Make bird go up again
        bird.flap(); // Make bird go up again
        bird.flap(); // Make bird go up again
        bird.flap(); // Make bird go up again
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Bird should collide with bottom pipe when close enough";
    }
}