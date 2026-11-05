/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be initialized";
        assert game.getBird() != null : "Bird should be initialized";
        assert game.getPipe() != null : "Pipe should be initialized";
        
        // Test that we can get initial score
        int initialScore = game.getScore();
        assert initialScore == 0 : "Initial score should be 0";
    }

    /**
     * Tests a simple core rule: collision detection between bird and pipe.
     * This verifies one small core rule functionality.
     */
    public void testCollisionDetectionBasic() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird above pipe)
        bird = new Bird(); // Reset bird to default position
        pipe = new Pipe(); // Reset pipe to default position
        
        // Move bird up
        bird.flap();
        bird.move(); // Move to simulate bird going up
        
        // Verify no collision
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert !collision : "No collision expected when bird is above pipe";
        
        // Test case 2: Collision with top pipe
        bird = new Bird(); // Reset bird
        pipe = new Pipe(); // Reset pipe
        
        // Position bird to collide with top pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        bird.move(); // Move bird up more
        
        // Verify collision with top pipe
        collision = collisionDetector.detectCollision(bird, pipe);
        assert collision : "Collision expected when bird hits top pipe";
    }

    /**
     * Main method to run the tests.
     * This serves as the entry point for the protocol test.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run initialization test
        test.testGameInitializationAndStart();
        System.out.println("Game initialization test passed");
        
        // Run collision detection test
        test.testCollisionDetectionBasic();
        System.out.println("Collision detection test passed");
        
        System.out.println("All protocol tests passed successfully!");
    }
}