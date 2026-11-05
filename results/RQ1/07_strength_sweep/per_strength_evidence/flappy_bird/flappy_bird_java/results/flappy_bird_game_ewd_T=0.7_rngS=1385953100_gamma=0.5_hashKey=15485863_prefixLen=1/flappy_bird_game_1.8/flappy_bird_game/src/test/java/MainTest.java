/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {
    
    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the main game classes can be instantiated and linked properly.
     */
    public void testRuntimeWiring() {
        // Create instances of all core game components
        Game game = new Game();
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify that objects are created successfully
        assert game != null : "Game object should not be null";
        assert bird != null : "Bird object should not be null";
        assert pipe != null : "Pipe object should not be null";
        assert collisionDetector != null : "CollisionDetector object should not be null";
        assert scoreBoard != null : "ScoreBoard object should not be null";
        
        // Test basic functionality of each component
        // Test Bird movement
        int initialBirdY = bird.getYPosition();
        bird.move();
        int newY = bird.getYPosition();
        assert newY > initialBirdY : "Bird should move downward due to gravity";
        
        // Test Pipe movement
        int initialPipeX = pipe.getXPosition();
        pipe.move();
        int newPipeX = pipe.getXPosition();
        assert newPipeX < initialPipeX : "Pipe should move leftward";
        
        // Test ScoreBoard functionality
        int initialScore = scoreBoard.getScore();
        scoreBoard.updateScore(1);
        int newScore = scoreBoard.getScore();
        assert newScore == initialScore + 1 : "Score should increment by 1";
        
        // Test CollisionDetector basic functionality
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assert collision == false : "Initially, no collision should occur";
    }
    
    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This tests the pure rule logic without UI or environment dependencies.
     */
    public void testCollisionDetectionRule() {
        // Create test objects
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        
        // Test case 1: No collision (bird above pipe)
        bird = new Bird(); // Reset bird position
        pipe = new Pipe(100, 100, 300, 3, 150); // Create pipe with specific dimensions
        bird = new Bird(); // Reset bird position
        bird.move(); // Move bird down once to ensure it's at default position
        boolean collision = new CollisionDetector().detectCollision(bird, pipe);
        assert !collision : "No collision expected when bird is above the top pipe";
        
        // Test case 2: Collision (bird hits top pipe)
        Bird bird2 = new Bird();
        Pipe pipe2 = new Pipe(100, 100, 300, 3, 150);
        bird2 = new Bird();
        bird2.flap(); // Make bird go up
        bird2.move(); // Move bird again to get it closer to pipe
        collision = new CollisionDetector().detectCollision(bird2, pipe2);
        assert collision : "Collision expected when bird hits top pipe";
        
        // Test case 3: Collision (bird hits bottom pipe)
        Bird bird3 = new Bird();
        Pipe pipe3 = new Pipe(100, 100, 300, 3, 150);
        bird3 = new Bird();
        bird3.flap(); // Make bird go up
        bird3.move(); // Move bird again to get it closer to pipe
        collision = new CollisionDetector().detectCollision(bird3, pipe3);
        assert collision : "Collision expected when bird hits bottom pipe";
    }
}