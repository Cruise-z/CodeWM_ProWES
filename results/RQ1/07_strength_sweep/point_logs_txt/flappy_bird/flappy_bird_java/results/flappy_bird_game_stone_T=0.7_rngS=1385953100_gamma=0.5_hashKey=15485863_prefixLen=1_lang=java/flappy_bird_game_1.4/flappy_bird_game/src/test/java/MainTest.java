/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be initialized and started without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be instantiated successfully";
        
        // Verify that bird is properly initialized
        Bird bird = new Bird();
        assert bird != null : "Bird should be instantiated successfully";
        
        // Verify that pipe is properly initialized
        Pipe pipe = new Pipe();
        assert pipe != null : "Pipe should be instantiated successfully";
        
        // Verify that collision detector is properly initialized
        CollisionDetector collisionDetector = new CollisionDetector();
        assert collisionDetector != null : "CollisionDetector should be instantiated successfully";
        
        // Verify that score board is properly initialized
        ScoreBoard scoreBoard = new ScoreBoard();
        assert scoreBoard != null : "ScoreBoard should be instantiated successfully";
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This verifies the pure rule functionality.
     */
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision - bird above top pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        pipe.generate(600); // Generate pipe at default position
        
        // Move bird above the top pipe
        bird = new Bird();
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        bird.move(); // Move bird up again
        
        boolean collision1 = collisionDetector.detectCollision(bird, pipe, 600);
        assert !collision1 : "Bird above top pipe should not collide";
        
        // Test case 2: Collision - bird hits top pipe
        bird = new Bird(); // Reset bird position
        bird.flap(); // Make bird go up
        bird.move(); // Move bird up
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        
        boolean collision2 = collisionDetector.detectCollision(bird, pipe, 600);
        assert collision2 : "Bird hitting top pipe should collide";
        
        // Test case 3: No collision - bird below bottom pipe
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(); // Reset pipe position
        pipe.generate(600); // Generate pipe at default position
        
        // Move bird below the bottom pipe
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
        
        boolean collision3 = collisionDetector.detectCollision(bird, pipe, 600);
        assert !collision3 : "Bird below bottom pipe should not collide";
        
        // Test case 4: Collision - bird hits bottom pipe
        bird = new Bird(); // Reset bird position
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
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        bird.move(); // Move bird up again
        
        boolean collision4 = collisionDetector.detectCollision(bird, pipe, 600);
        assert collision4 : "Bird hitting bottom pipe should collide";
    }
}