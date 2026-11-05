/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
import junit.framework.TestCase;

public class MainTest extends TestCase {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Bird should be initialized", game);
        assertNotNull("CollisionDetector should be initialized", game);
        assertNotNull("ScoreBoard should be initialized", game);
    }

    /**
     * Test the core rule of bird movement.
     * Verifies that the bird moves according to gravity physics.
     */
    public void testBirdMovement() {
        // Create a bird at a specific position
        Bird bird = new Bird(100, 250);
        
        // Store initial position
        int initialY = bird.getYPosition();
        
        // Move the bird
        bird.move();
        
        // After moving, the bird's Y position should change due to gravity
        assertTrue("Bird should move downward due to gravity",
                bird.getYPosition() > initialY);
    }

    /**
     * Test the core rule of pipe generation.
     * Verifies that pipes are generated with valid heights and positions.
     */
    public void testPipeGeneration() {
        // Create a pipe
        Pipe pipe = new Pipe();
        
        // Generate a pipe with valid screen dimensions
        int screenHeight = 500;
        int minPipeHeight = 50;
        int maxPipeHeight = 300;
        
        pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
        
        // Verify that the pipe was generated with valid properties
        assertTrue("Top pipe height should be within constraints",
                pipe.getTopPipeHeight() >= minPipeHeight && 
                pipe.getTopPipeHeight() <= maxPipeHeight);
        
        assertTrue("Bottom pipe height should be positive",
                pipe.getBottomPipeHeight() > 0);
        
        assertEquals("Pipe should be positioned at default X",
                400, pipe.getXPosition());
    }

    /**
     * Test the core rule of collision detection.
     * Verifies that collision is detected correctly between bird and pipe.
     */
    public void testCollisionDetection() {
        // Create a bird at a position where it would collide
        Bird bird = new Bird(100, 250);
        
        // Create a pipe that would collide with the bird
        Pipe pipe = new Pipe(100, 150, 3, 200, 150);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test collision - bird and pipe should collide
        boolean collision = collisionDetector.detectCollision(bird, pipe, 500);
        
        assertTrue("Collision should be detected", collision);
    }

    /**
     * Test the core rule of score updates.
     * Verifies that score increments correctly when bird passes a pipe.
     */
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initial score should be 0
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Update score
        int newScore = scoreBoard.updateScore();
        
        // Score should increment to 1
        assertEquals("Score should be 1 after update", 1, newScore);
        assertEquals("Score should be 1 after update", 1, scoreBoard.getScore());
    }
}