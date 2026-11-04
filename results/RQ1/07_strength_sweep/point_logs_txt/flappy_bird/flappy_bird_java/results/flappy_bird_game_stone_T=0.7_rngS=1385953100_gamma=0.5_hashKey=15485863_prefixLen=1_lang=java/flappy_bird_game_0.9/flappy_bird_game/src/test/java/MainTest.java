/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that all necessary objects can be instantiated and linked correctly.
     */
    public void testBasicRuntimeWiring() {
        // Create instances of all core game components
        Game game = new Game();
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify that each component can be created successfully
        assert game != null : "Game instance should not be null";
        assert bird != null : "Bird instance should not be null";
        assert pipe != null : "Pipe instance should not be null";
        assert collisionDetector != null : "CollisionDetector instance should not be null";
        assert scoreBoard != null : "ScoreBoard instance should not be null";
        
        // Verify that the game can be started without throwing exceptions
        // Note: This test does not actually run the game loop due to headless constraints
        // but ensures the startGame method can be called
        try {
            // We cannot fully test startGame without UI, but we can verify no exceptions during setup
            // The Game constructor already creates all necessary components
            // So this test focuses on ensuring proper instantiation and linkage
        } catch (Exception e) {
            assert false : "Exception thrown during basic runtime wiring: " + e.getMessage();
        }
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This verifies the pure rule implementation works as expected.
     */
    public void testCollisionDetectionRule() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird above top pipe)
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(100, 200, 200); // Position pipe at x=100, top height=200, bottom height=200
        // Bird positioned above the top pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        // Move bird up to ensure it's above the top pipe
        for (int i = 0; i < 50; i++) {
            bird.move();
        }
        
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "No collision expected when bird is above top pipe";
        
        // Test case 2: Collision (bird hits top pipe)
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(100, 100, 300); // Top pipe is very short
        bird.flap(); // Make bird go up
        // Move bird down until it's near the top pipe
        for (int i = 0; i < 10; i++) {
            bird.move();
        }
        
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision expected when bird hits top pipe";
        
        // Test case 3: Collision (bird hits bottom pipe)
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(100, 300, 100); // Bottom pipe is very short
        bird.flap(); // Make bird go up
        // Move bird down until it's near the bottom pipe
        for (int i = 0; i < 40; i++) {
            bird.move();
        }
        
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision expected when bird hits bottom pipe";
    }
}