/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game initializes correctly
        assertNotNull(game);
        assertFalse(game.isRunning());
        
        // Test that we can call flap without issues
        assertDoesNotThrow(() -> game.flap());
        
        // Test that we can get the initial score
        assertEquals(0, game.getScore());
    }

    /**
     * Tests the core collision detection rule with a simple case.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe(200); // Position pipe at x=200
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird should not collide with pipe at start (no collision)
        assertFalse(collisionDetector.detectCollision(bird, pipe));
        
        // Test case 2: Move bird down to simulate collision with top pipe
        bird.setYPosition(100); // Position bird near top pipe
        assertTrue(collisionDetector.detectCollision(bird, pipe));
        
        // Test case 3: Move bird up to avoid collision
        bird.setYPosition(200); // Position bird above pipe
        assertFalse(collisionDetector.detectCollision(bird, pipe));
    }

    /**
     * Tests that the score board correctly updates when a pipe is passed.
     */
    @Test
    public void testScoreUpdate() {
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initial score should be 0
        assertEquals(0, scoreBoard.getScore());
        
        // Update score
        int newScore = scoreBoard.updateScore();
        
        // Score should be incremented by 1
        assertEquals(1, newScore);
        assertEquals(1, scoreBoard.getScore());
        
        // Update score again
        newScore = scoreBoard.updateScore();
        
        // Score should be incremented to 2
        assertEquals(2, newScore);
        assertEquals(2, scoreBoard.getScore());
    }

    /**
     * Tests that the bird moves correctly with gravity.
     */
    @Test
    public void testBirdMovement() {
        Bird bird = new Bird();
        
        // Initial position and velocity
        assertEquals(250.0, bird.getYPosition());
        assertEquals(0.0, bird.getYVelocity());
        
        // Move bird once
        bird.move();
        
        // Check that velocity increased due to gravity
        assertTrue(bird.getYVelocity() > 0);
        
        // Check that position changed accordingly
        assertTrue(bird.getYPosition() > 250.0);
    }

    /**
     * Tests that pipes are generated with correct properties.
     */
    @Test
    public void testPipeGeneration() {
        Pipe pipe = Pipe.generate();
        
        // Check that pipe is created at the right edge
        assertEquals(800, pipe.getXPosition());
        
        // Check that pipe height is within valid range
        assertTrue(pipe.getTopHeight() >= 50 && pipe.getTopHeight() <= 350);
        
        // Check that pipe has correct dimensions
        assertEquals(50, pipe.getWidth());
        assertEquals(150, pipe.getGap());
    }
}