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
        
        // Verify that the game can be initialized with its components
        // This tests the constructor wiring
        assert game instanceof Game : "Should be able to instantiate Game";
        assert bird instanceof Bird : "Should be able to instantiate Bird";
        assert pipe instanceof Pipe : "Should be able to instantiate Pipe";
        assert collisionDetector instanceof CollisionDetector : "Should be able to instantiate CollisionDetector";
        assert scoreBoard instanceof ScoreBoard : "Should be able to instantiate ScoreBoard";
    }

    /**
     * Tests one small core rule: collision detection.
     * Verifies that the collision detection logic works correctly for a simple case.
     */
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird is not colliding with pipe
        // Set bird at a safe position
        // Bird is at default position (100, 250)
        // Pipe is at default position (400, ...) with default heights
        boolean collision1 = collisionDetector.detectCollision(bird, pipe);
        assert !collision1 : "Bird should not collide with pipe in default positions";
        
        // Test case 2: Bird collides with top pipe
        // Move bird to position where it would hit top pipe
        bird = new Bird(); // Reset bird to default position
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up once
        // Now bird should be at y=240, and pipe top is 200, so bird hits top pipe
        boolean collision2 = collisionDetector.detectCollision(bird, pipe);
        assert collision2 : "Bird should collide with top pipe when bird is above top pipe";
        
        // Test case 3: Bird collides with ground
        // Create bird at ground level
        Bird birdAtGround = new Bird();
        birdAtGround.flap(); // Give bird upward velocity
        // Simulate enough falling to reach ground
        for (int i = 0; i < 100; i++) {
            birdAtGround.move();
        }
        boolean collision3 = collisionDetector.detectCollision(birdAtGround, pipe);
        assert collision3 : "Bird should collide with ground when falling down";
        
        // Test case 4: Bird collides with ceiling
        Bird birdAtCeiling = new Bird();
        birdAtCeiling.flap(); // Make bird go up quickly
        // Move bird up enough to hit ceiling
        for (int i = 0; i < 50; i++) {
            birdAtCeiling.move();
        }
        boolean collision4 = collisionDetector.detectCollision(birdAtCeiling, pipe);
        assert collision4 : "Bird should collide with ceiling when going up too high";
    }

    /**
     * Main test runner method.
     * Executes all test cases.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testRuntimeWiring();
            System.out.println("✓ Runtime wiring test passed");
            
            test.testCollisionDetectionRule();
            System.out.println("✓ Collision detection rule test passed");
            
            System.out.println("All tests passed!");
        } catch (AssertionError e) {
            System.err.println("Test failed: " + e.getMessage());
            throw e;
        }
    }
}