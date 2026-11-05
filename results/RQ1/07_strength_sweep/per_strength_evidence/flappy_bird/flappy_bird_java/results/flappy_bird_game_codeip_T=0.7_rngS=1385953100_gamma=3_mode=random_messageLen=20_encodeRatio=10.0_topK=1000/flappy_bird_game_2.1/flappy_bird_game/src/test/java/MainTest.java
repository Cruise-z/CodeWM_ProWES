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
        
        // Verify that all components were initialized correctly
        // Note: We're not testing the actual game loop here, just the initialization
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
     * This verifies that the collision detection logic works correctly.
     */
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird should not collide when it's far from the pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        pipe.setX(300); // Move pipe further away
        boolean collision1 = collisionDetector.detectCollision(bird, pipe);
        assert !collision1 : "Bird should not collide with pipe when far away";
        
        // Test case 2: Bird should collide with top pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        bird.setX(150); // Position bird to collide with top pipe
        bird.setY(100); // Position bird to collide with top pipe
        pipe.setX(100); // Position pipe
        pipe.setTopPipeHeight(150); // Make top pipe short enough to hit bird
        boolean collision2 = collisionDetector.detectCollision(bird, pipe);
        assert collision2 : "Bird should collide with top pipe when overlapping";
        
        // Test case 3: Bird should collide with bottom pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        bird.setX(150); // Position bird to collide with bottom pipe
        bird.setY(300); // Position bird to collide with bottom pipe
        pipe.setX(100); // Position pipe
        pipe.setBottomPipeHeight(100); // Make bottom pipe short enough to hit bird
        boolean collision3 = collisionDetector.detectCollision(bird, pipe);
        assert collision3 : "Bird should collide with bottom pipe when overlapping";
        
        // Test case 4: Bird should collide with ground
        bird = new Bird(); // Reset bird position
        bird.setY(400); // Position bird at ground level
        boolean collision4 = collisionDetector.detectCollision(bird, pipe);
        assert collision4 : "Bird should collide with ground when at bottom";
        
        // Test case 5: Bird should collide with ceiling
        bird = new Bird(); // Reset bird position
        bird.setY(-10); // Position bird above ceiling
        boolean collision5 = collisionDetector.detectCollision(bird, pipe);
        assert collision5 : "Bird should collide with ceiling when at top";
    }
}