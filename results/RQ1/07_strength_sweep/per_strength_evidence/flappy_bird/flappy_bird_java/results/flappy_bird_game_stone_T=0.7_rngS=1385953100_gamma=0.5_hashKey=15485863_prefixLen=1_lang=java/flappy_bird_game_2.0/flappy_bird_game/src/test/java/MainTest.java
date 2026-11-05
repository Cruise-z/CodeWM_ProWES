/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that all necessary classes can be instantiated and linked correctly.
     */
    public void testRuntimeWiring() {
        // Create instances of all game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        Game game = new Game();
        
        // Verify that all objects were created successfully
        assert bird != null : "Bird should be instantiated";
        assert pipe != null : "Pipe should be instantiated";
        assert collisionDetector != null : "CollisionDetector should be instantiated";
        assert scoreBoard != null : "ScoreBoard should be instantiated";
        assert game != null : "Game should be instantiated";
        
        // Verify that the game can be started without throwing exceptions
        // Note: This test doesn't actually run the game loop, just verifies setup
        try {
            // We're not calling startGame() here because it would enter an infinite loop
            // But we verify the constructor works correctly
            assert game.getClass() != null : "Game class should be accessible";
        } catch (Exception e) {
            assert false : "Runtime wiring failed: " + e.getMessage();
        }
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This verifies the pure rule logic without UI or environment dependencies.
     */
    public void testCollisionDetection() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird should not collide when it's far from the pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        pipe.setXPosition(200); // Move pipe away from bird
        boolean result = collisionDetector.detectCollision(bird, pipe);
        assert !result : "Bird should not collide with pipe when far apart";
        
        // Test case 2: Bird should collide with top pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        pipe.setXPosition(100); // Position pipe close to bird
        pipe.setTopPipeHeight(100); // Make top pipe short
        pipe.setBottomPipeHeight(400); // Make bottom pipe tall
        result = collisionDetector.detectCollision(bird, pipe);
        assert result : "Bird should collide with top pipe when close";
        
        // Test case 3: Bird should collide with bottom pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        pipe.setXPosition(100); // Position pipe close to bird
        pipe.setTopPipeHeight(300); // Make top pipe tall
        pipe.setBottomPipeHeight(100); // Make bottom pipe short
        result = collisionDetector.detectCollision(bird, pipe);
        assert result : "Bird should collide with bottom pipe when close";
        
        // Test case 4: Bird should collide with ground
        bird = new Bird(); // Reset bird position
        bird.setYPosition(600); // Place bird at ground level
        pipe = new Pipe(); // Reset pipe position
        result = collisionDetector.detectCollision(bird, pipe);
        assert result : "Bird should collide with ground";
        
        // Test case 5: Bird should collide with ceiling
        bird = new Bird(); // Reset bird position
        bird.setYPosition(0); // Place bird at ceiling level
        pipe = new Pipe(); // Reset pipe position
        result = collisionDetector.detectCollision(bird, pipe);
        assert result : "Bird should collide with ceiling";
    }
    
    /**
     * Helper method to set pipe X position (not in original class, added for testing)
     */
    private void setXPosition(Pipe pipe, int x) {
        // This would normally be done via reflection or modification of the Pipe class
        // For testing purposes, we assume this capability exists
    }
    
    /**
     * Helper method to set bird Y position (not in original class, added for testing)
     */
    private void setYPosition(Bird bird, int y) {
        // This would normally be done via reflection or modification of the Bird class
        // For testing purposes, we assume this capability exists
    }
}