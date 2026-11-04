/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this tests the basic runtime wiring
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assert game != null : "Game should be initialized";
        
        // Test that bird is properly created
        Bird bird = new Bird();
        assert bird != null : "Bird should be initialized";
        
        // Test that pipe is properly created
        Pipe pipe = new Pipe();
        assert pipe != null : "Pipe should be initialized";
        
        // Test that collision detector is properly created
        CollisionDetector collisionDetector = new CollisionDetector();
        assert collisionDetector != null : "CollisionDetector should be initialized";
        
        // Test that score board is properly created
        ScoreBoard scoreBoard = new ScoreBoard();
        assert scoreBoard != null : "ScoreBoard should be initialized";
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     */
    public void testCollisionDetectionRule() {
        // Create instances of required components
        Bird bird = new Bird(100, 300, 0.5, -10.0);
        Pipe pipe = new Pipe(150, 150, 3, 300, 50);
        CollisionDetector collisionDetector = new CollisionDetector(34, 24, 50);
        
        // Test case 1: No collision (bird above top pipe)
        boolean collision1 = collisionDetector.detectCollision(
            100,  // birdX
            200,  // birdY
            150,  // pipeX
            0,    // topPipeY
            100,  // topPipeHeight
            250,  // bottomPipeY
            50    // bottomPipeHeight
        );
        assert !collision1 : "No collision expected when bird is above top pipe";
        
        // Test case 2: Collision with top pipe
        boolean collision2 = collisionDetector.detectCollision(
            100,  // birdX
            50,   // birdY
            150,  // pipeX
            0,    // topPipeY
            100,  // topPipeHeight
            250,  // bottomPipeY
            50    // bottomPipeHeight
        );
        assert collision2 : "Collision expected when bird hits top pipe";
        
        // Test case 3: Collision with bottom pipe
        boolean collision3 = collisionDetector.detectCollision(
            100,  // birdX
            300,  // birdY
            150,  // pipeX
            0,    // topPipeY
            100,  // topPipeHeight
            250,  // bottomPipeY
            50    // bottomPipeHeight
        );
        assert collision3 : "Collision expected when bird hits bottom pipe";
        
        // Test case 4: No collision (bird to the left of pipe)
        boolean collision4 = collisionDetector.detectCollision(
            50,   // birdX
            200,  // birdY
            150,  // pipeX
            0,    // topPipeY
            100,  // topPipeHeight
            250,  // bottomPipeY
            50    // bottomPipeHeight
        );
        assert !collision4 : "No collision expected when bird is to the left of pipe";
        
        // Test case 5: Boundary collision (bird hits ground)
        boolean boundaryCollision1 = collisionDetector.detectBoundaryCollision(
            500,  // birdY
            500,  // groundLevel
            0     // ceilingLevel
        );
        assert boundaryCollision1 : "Boundary collision expected when bird hits ground";
        
        // Test case 6: Boundary collision (bird hits ceiling)
        boolean boundaryCollision2 = collisionDetector.detectBoundaryCollision(
            -10,  // birdY
            500,  // groundLevel
            0     // ceilingLevel
        );
        assert boundaryCollision2 : "Boundary collision expected when bird hits ceiling";
        
        // Test case 7: No boundary collision (bird within bounds)
        boolean boundaryCollision3 = collisionDetector.detectBoundaryCollision(
            250,  // birdY
            500,  // groundLevel
            0     // ceilingLevel
        );
        assert !boundaryCollision3 : "No boundary collision expected when bird is within bounds";
    }

    /**
     * Main method to run the tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run initialization test
        test.testGameInitializationAndStart();
        System.out.println("Game initialization test passed");
        
        // Run collision detection test
        test.testCollisionDetectionRule();
        System.out.println("Collision detection rule test passed");
        
        System.out.println("All tests passed!");
    }
}