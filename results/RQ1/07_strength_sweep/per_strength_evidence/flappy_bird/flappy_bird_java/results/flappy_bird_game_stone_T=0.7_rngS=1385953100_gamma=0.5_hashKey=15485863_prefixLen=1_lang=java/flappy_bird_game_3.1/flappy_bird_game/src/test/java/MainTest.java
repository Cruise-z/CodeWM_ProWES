/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the main game classes can be instantiated and linked correctly.
     */
    public void testRuntimeWiring() {
        // Create instances of all core components
        Game game = new Game();
        Bird bird = game.getBird();
        Pipe pipe = game.getPipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify that objects are properly initialized
        assert game != null : "Game should not be null";
        assert bird != null : "Bird should not be null";
        assert pipe != null : "Pipe should not be null";
        assert collisionDetector != null : "CollisionDetector should not be null";
        assert scoreBoard != null : "ScoreBoard should not be null";
        
        // Verify initial state
        assert bird.getXPosition() == 100 : "Bird x position should be default";
        assert bird.getYPosition() == 250 : "Bird y position should be default";
        assert pipe.getXPosition() == 400 : "Pipe x position should be default";
        assert pipe.getTopPipeHeight() == 200 : "Pipe top height should be default";
        assert pipe.getBottomPipeHeight() == 200 : "Pipe bottom height should be default";
        assert scoreBoard.getScore() == 0 : "Score should be zero initially";
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * Verifies that collision is detected correctly under specific conditions.
     */
    public void testCollisionDetectionRule() {
        // Create game components
        Game game = new Game();
        Bird bird = game.getBird();
        Pipe pipe = game.getPipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird collides with top pipe
        bird = new Bird();
        pipe = new Pipe(100, 100, 400); // Top pipe height 100, bottom 400
        bird.move(); // Move bird to ensure it's at default position
        
        // Move bird to position where it would collide with top pipe
        bird = new Bird();
        bird.flap(); // Give bird upward velocity
        for (int i = 0; i < 10; i++) {
            bird.move(); // Move bird upward
        }
        
        // Now check collision - bird should be above top pipe
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "Bird should not collide with top pipe in this setup";
        
        // Test case 2: Bird collides with bottom pipe
        bird = new Bird();
        pipe = new Pipe(100, 200, 200); // Middle position
        bird.move(); // Move bird down
        for (int i = 0; i < 5; i++) {
            bird.move(); // Move bird down
        }
        
        collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "Bird should not collide with bottom pipe in this setup";
        
        // Test case 3: Bird collides with ceiling
        bird = new Bird();
        bird = new Bird();
        bird.flap(); // Give bird upward velocity
        for (int i = 0; i < 30; i++) {
            bird.move(); // Move bird upward until it hits ceiling
        }
        
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Bird should collide with ceiling";
        
        // Test case 4: Bird collides with ground
        bird = new Bird();
        // Move bird down until it hits ground
        for (int i = 0; i < 50; i++) {
            bird.move(); // Move bird down
        }
        
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Bird should collide with ground";
    }
}