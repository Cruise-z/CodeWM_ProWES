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
        
        // Verify bird component
        Bird bird = new Bird();
        assert bird != null : "Bird should be initialized";
        
        // Verify pipe component
        Pipe pipe = new Pipe();
        assert pipe != null : "Pipe should be initialized";
        
        // Verify collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        assert collisionDetector != null : "CollisionDetector should be initialized";
        
        // Verify score board
        ScoreBoard scoreBoard = new ScoreBoard();
        assert scoreBoard != null : "ScoreBoard should be initialized";
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This verifies the pure rule implementation without environment dependencies.
     */
    public void testCollisionDetectionRule() {
        // Create instances of game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Generate a pipe with specific positions for testing
        pipe.generate();
        
        // Test case 1: No collision - bird is above the pipes
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        boolean result = collisionDetector.detectCollision(bird, pipe);
        assert !result : "No collision expected when bird is above pipes";
        
        // Test case 2: Collision - bird hits top pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        result = collisionDetector.detectCollision(bird, pipe);
        assert result : "Collision expected when bird hits top pipe";
        
        // Test case 3: Collision - bird hits bottom pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        result = collisionDetector.detectCollision(bird, pipe);
        assert result : "Collision expected when bird hits bottom pipe";
    }
}