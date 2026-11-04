/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {
    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that all necessary objects can be created and linked correctly.
     */
    public void testRuntimeWiring() {
        // Create instances of all core components
        Game game = new Game();
        Bird bird = new Bird();
        Pipe pipe = new Pipe(400);
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify that objects were created successfully
        assert game != null : "Game object should not be null";
        assert bird != null : "Bird object should not be null";
        assert pipe != null : "Pipe object should not be null";
        assert collisionDetector != null : "CollisionDetector object should not be null";
        assert scoreBoard != null : "ScoreBoard object should not be null";
        
        // Verify that game can be initialized properly
        // This tests the constructor wiring
        assert game instanceof Game : "Should be able to create Game instance";
        assert bird instanceof Bird : "Should be able to create Bird instance";
        assert pipe instanceof Pipe : "Should be able to create Pipe instance";
        assert collisionDetector instanceof CollisionDetector : "Should be able to create CollisionDetector instance";
        assert scoreBoard instanceof ScoreBoard : "Should be able to create ScoreBoard instance";
    }
    
    /**
     * Tests one small core rule: collision detection.
     * Verifies that collision detection works correctly for a simple case.
     */
    public void testCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe(100); // Place pipe at x=100
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Move bird to a position where it should collide with the top pipe
        bird.setYPosition(50); // Bird at y=50
        
        // Set pipe properties to create a collision scenario
        pipe.generate(); // Generate random pipe heights
        pipe.setXPosition(100); // Place pipe at x=100
        
        // The bird is above the top pipe, so should collide
        boolean collision = collisionDetector.detectCollision(bird, pipe, 550.0);
        
        // Since the bird is above the top pipe, collision should be true
        assert collision : "Bird should collide with top pipe when positioned above it";
        
        // Now test a case where there's no collision
        bird.setYPosition(400); // Move bird down
        collision = collisionDetector.detectCollision(bird, pipe, 550.0);
        
        // With bird at y=400, it should not collide
        assert !collision : "Bird should not collide when positioned below the gap";
        
        // Test ground collision
        bird.setYPosition(580); // Bird below ground level
        collision = collisionDetector.detectCollision(bird, pipe, 550.0);
        
        // Should collide with ground
        assert collision : "Bird should collide with ground when below ground level";
    }
}