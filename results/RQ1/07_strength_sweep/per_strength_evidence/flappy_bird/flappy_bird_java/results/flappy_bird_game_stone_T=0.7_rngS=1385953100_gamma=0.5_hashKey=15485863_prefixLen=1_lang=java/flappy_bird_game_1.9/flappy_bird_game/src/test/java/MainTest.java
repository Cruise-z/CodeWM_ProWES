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
        // Create a new game instance through the Main class
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assert game != null : "Game should not be null";
        assert game.getBird() != null : "Bird should not be null";
        assert game.getPipe() != null : "Pipe should not be null";
        assert game.getCollisionDetector() != null : "CollisionDetector should not be null";
        assert game.getScoreBoard() != null : "ScoreBoard should not be null";
        
        // Verify initial game state
        assert !game.isRunning() : "Game should not be running initially";
    }

    /**
     * Tests one small core rule: collision detection.
     * Verifies that the collision detector correctly identifies collisions.
     */
    public void testCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird above top pipe)
        bird = new Bird();
        bird.flap(); // Make bird go up
        pipe = new Pipe();
        pipe.generate(); // Generate a new pipe
        
        // Move bird above the top pipe
        bird.move();
        bird.move();
        bird.move();
        
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "No collision expected when bird is above top pipe";
        
        // Test case 2: Collision with ceiling
        Bird bird2 = new Bird();
        bird2.flap(); // Make bird go up
        bird2.flap(); // Make bird go up again
        bird2.flap(); // Make bird go up again
        
        // Move bird above ceiling
        for (int i = 0; i < 10; i++) {
            bird2.move();
        }
        
        collision = collisionDetector.detectCollision(bird2, pipe);
        assert collision : "Collision expected when bird hits ceiling";
        
        // Test case 3: Collision with ground
        Bird bird3 = new Bird();
        bird3 = new Bird();
        bird3.flap(); // Make bird go up
        bird3.flap(); // Make bird go up again
        
        // Move bird below ground
        for (int i = 0; i < 100; i++) {
            bird3.move();
        }
        
        collision = collisionDetector.detectCollision(bird3, pipe);
        assert collision : "Collision expected when bird hits ground";
        
        // Test case 4: Collision with pipe (bird hits top of pipe)
        Bird bird4 = new Bird();
        bird4 = new Bird();
        bird4.flap(); // Make bird go up
        bird4.flap(); // Make bird go up again
        
        // Move bird to pipe position
        for (int i = 0; i < 5; i++) {
            bird4.move();
        }
        
        pipe = new Pipe();
        pipe.generate(); // Generate a new pipe
        
        // Move bird to pipe position
        for (int i = 0; i < 5; i++) {
            bird4.move();
        }
        
        collision = collisionDetector.detectCollision(bird4, pipe);
        assert collision : "Collision expected when bird hits top of pipe";
        
        // Test case 5: Collision with pipe (bird hits bottom of pipe)
        Bird bird5 = new Bird();
        bird5 = new Bird();
        bird5.flap(); // Make bird go up
        bird5.flap(); // Make bird go up again
        
        // Move bird to pipe position
        for (int i = 0; i < 5; i++) {
            bird5.move();
        }
        
        pipe = new Pipe();
        pipe.generate(); // Generate a new pipe
        
        // Move bird to bottom of pipe
        for (int i = 0; i < 10; i++) {
            bird5.move();
        }
        
        collision = collisionDetector.detectCollision(bird5, pipe);
        assert collision : "Collision expected when bird hits bottom of pipe";
    }

    /**
     * Runs all tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run runtime wiring test
        test.testRuntimeWiring();
        System.out.println("Runtime wiring test passed");
        
        // Run collision detection test
        test.testCollisionDetection();
        System.out.println("Collision detection test passed");
        
        System.out.println("All tests passed!");
    }
}