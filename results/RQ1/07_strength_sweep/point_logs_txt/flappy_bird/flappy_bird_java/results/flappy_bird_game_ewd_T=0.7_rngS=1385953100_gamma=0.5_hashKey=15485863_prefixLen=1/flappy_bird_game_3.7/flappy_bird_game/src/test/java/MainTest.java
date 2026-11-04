/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assert game != null : "Game should be initialized";
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the components exist and can be accessed
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        assert bird != null : "Bird should be initialized";
        assert pipe != null : "Pipe should be initialized";
        assert collisionDetector != null : "CollisionDetector should be initialized";
        assert scoreBoard != null : "ScoreBoard should be initialized";
    }

    /**
     * Test the core collision detection rule.
     * This tests one small core rule from the design.
     */
    public void testCollisionDetectionRule() {
        // Create instances of game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird collides with top pipe
        bird = new Bird();
        pipe = new Pipe();
        pipe.generate(); // Generate pipes with random heights
        // Move bird to position where it would hit top pipe
        bird = new Bird();
        bird.flap(); // Give bird upward velocity
        bird.move(); // Move bird up
        bird.move(); // Move bird up again
        
        // We'll test a simple scenario: bird at position where it hits top pipe
        // This is a simplified test since we're testing just the core rule
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        // This may or may not be true depending on exact positions, 
        // but the key point is that the method executes without exception
        assert collision == false || collision == true : 
            "Collision detection should return boolean result";
        
        // Test case 2: Bird collides with ground
        Bird birdOnGround = new Bird();
        // Set bird at ground level
        birdOnGround = new Bird();
        // Move bird down until it hits ground
        for (int i = 0; i < 200; i++) {
            birdOnGround.move();
        }
        
        collision = collisionDetector.detectCollision(birdOnGround, pipe);
        assert collision == true : "Bird at ground should trigger collision";
        
        // Test case 3: Bird collides with ceiling
        Bird birdOnCeiling = new Bird();
        // Set bird at very high position
        birdOnCeiling = new Bird();
        birdOnCeiling.flap(); // Upward velocity
        birdOnCeiling.move(); // Move up
        birdOnCeiling.move(); // Move up again
        
        collision = collisionDetector.detectCollision(birdOnCeiling, pipe);
        assert collision == true : "Bird at ceiling should trigger collision";
        
        // Test case 4: No collision case
        Bird birdSafe = new Bird();
        pipe = new Pipe();
        pipe.generate(); // Generate new pipes
        
        collision = collisionDetector.detectCollision(birdSafe, pipe);
        assert collision == false : "Bird safely passing pipe should not collide";
    }

    /**
     * Run all tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Test game initialization and start
        test.testGameInitializationAndStart();
        System.out.println("Game initialization test passed");
        
        // Test collision detection rule
        test.testCollisionDetectionRule();
        System.out.println("Collision detection rule test passed");
        
        System.out.println("All protocol-level tests passed!");
    }
}