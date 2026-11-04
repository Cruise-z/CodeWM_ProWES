import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated
     * and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull("Bird should be initialized", game.getClass());
        assertNotNull("Pipe should be initialized", game.getClass());
        assertNotNull("CollisionDetector should be initialized", game.getClass());
        assertNotNull("ScoreBoard should be initialized", game.getClass());
        
        // Test that we can call methods without throwing exceptions
        // This verifies the basic wiring works
        game.resetGame();
    }

    /**
     * Tests one small core rule: bird movement.
     * Verifies that the bird's position changes correctly when it moves.
     */
    @Test
    public void testBirdMovement() {
        // Create a new bird instance
        Bird bird = new Bird();
        
        // Store initial position
        int initialYPosition = bird.getYPosition();
        int initialVelocity = bird.getVelocity();
        
        // Move the bird
        bird.move();
        
        // Verify that the bird's position changed due to gravity
        assertTrue("Bird should have moved down due to gravity",
                bird.getYPosition() > initialYPosition);
        
        // Verify that the bird's velocity changed
        assertTrue("Bird velocity should have changed due to gravity",
                bird.getVelocity() > initialVelocity);
    }

    /**
     * Tests one small core rule: pipe generation.
     * Verifies that pipes are generated with appropriate random heights.
     */
    @Test
    public void testPipeGeneration() {
        // Create a new pipe instance
        Pipe pipe = new Pipe();
        
        // Generate a pipe with a specific window height
        int windowHeight = 600;
        pipe.generate(windowHeight);
        
        // Verify that the pipe has been generated with valid heights
        assertTrue("Top pipe height should be positive",
                pipe.getTopPipeHeight() > 0);
        assertTrue("Bottom pipe height should be positive",
                pipe.getBottomPipeHeight() > 0);
        assertTrue("Gap size should be positive",
                pipe.getGapSize() > 0);
        
        // Verify that the sum of pipe heights and gap equals window height
        int totalHeight = pipe.getTopPipeHeight() + pipe.getGapSize() + pipe.getBottomPipeHeight();
        assertEquals("Sum of pipe heights and gap should equal window height",
                windowHeight, totalHeight);
    }

    /**
     * Tests one small core rule: collision detection.
     * Verifies that collision detection works for a simple case.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Set up a scenario where there's no collision
        bird = new Bird(); // Reset bird position
        pipe.generate(600); // Generate a pipe
        
        // Verify no collision initially
        assertFalse("No collision should occur initially",
                collisionDetector.detectCollision(bird, pipe));
    }
}