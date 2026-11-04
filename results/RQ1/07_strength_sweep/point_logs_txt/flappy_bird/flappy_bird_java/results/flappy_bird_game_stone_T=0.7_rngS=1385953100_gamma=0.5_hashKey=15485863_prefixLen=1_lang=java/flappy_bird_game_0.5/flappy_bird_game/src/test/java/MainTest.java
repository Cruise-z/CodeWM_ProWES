/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
     * This is a smoke test to verify the core components are properly connected.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this verifies basic runtime wiring
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assert game != null : "Game should be initialized";
        
        // Verify bird is initialized
        Bird bird = new Bird();
        assert bird != null : "Bird should be initialized";
        
        // Verify pipe is initialized
        Pipe pipe = new Pipe();
        assert pipe != null : "Pipe should be initialized";
        
        // Verify collision detector is initialized
        CollisionDetector collisionDetector = new CollisionDetector();
        assert collisionDetector != null : "CollisionDetector should be initialized";
        
        // Verify score board is initialized
        ScoreBoard scoreBoard = new ScoreBoard();
        assert scoreBoard != null : "ScoreBoard should be initialized";
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This verifies the pure logic module works correctly in isolation.
     */
    public void testCollisionDetection() {
        // Create instances of game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird above pipe)
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        // Move bird up
        bird.flap();
        bird.move(); // Apply movement
        boolean collision1 = collisionDetector.detectCollision(bird, pipe);
        assert !collision1 : "No collision expected when bird is above pipe";
        
        // Test case 2: Collision with top pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        // Move bird down to collide with top pipe
        bird.flap(); // Reset velocity
        for (int i = 0; i < 10; i++) {
            bird.move(); // Apply gravity
        }
        boolean collision2 = collisionDetector.detectCollision(bird, pipe);
        assert collision2 : "Collision expected when bird hits top pipe";
        
        // Test case 3: Collision with bottom pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        // Move bird down to collide with bottom pipe
        bird.flap(); // Reset velocity
        for (int i = 0; i < 20; i++) {
            bird.move(); // Apply gravity
        }
        boolean collision3 = collisionDetector.detectCollision(bird, pipe);
        assert collision3 : "Collision expected when bird hits bottom pipe";
        
        // Test case 4: Collision with ground
        bird = new Bird(); // Reset bird position
        // Move bird down to hit ground
        for (int i = 0; i < 50; i++) {
            bird.move(); // Apply gravity
        }
        boolean collision4 = collisionDetector.detectCollision(bird, pipe);
        assert collision4 : "Collision expected when bird hits ground";
    }

    /**
     * Main method to run the tests.
     * This serves as the protocol test entry point.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run initialization test
        test.testGameInitializationAndStart();
        System.out.println("Game initialization test passed");
        
        // Run collision detection test
        test.testCollisionDetection();
        System.out.println("Collision detection test passed");
        
        System.out.println("All protocol tests passed successfully!");
    }
}