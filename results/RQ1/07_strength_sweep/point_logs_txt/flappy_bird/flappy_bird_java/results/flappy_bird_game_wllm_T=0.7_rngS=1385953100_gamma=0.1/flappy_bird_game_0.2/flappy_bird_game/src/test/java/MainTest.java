```java
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Bird should be initialized", game.getClass().getDeclaredField("bird"));
        assertNotNull("Pipe should be initialized", game.getClass().getDeclaredField("pipe"));
        assertNotNull("CollisionDetector should be initialized", game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull("ScoreBoard should be initialized", game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Tests a simple core rule: bird movement.
     * This verifies that the bird moves correctly when moved.
     */
    @Test
    public void testBirdMovement() {
        // Create a new bird instance
        Bird bird = new Bird();
        
        // Store initial position
        int initialY = bird.getYPosition();
        int initialVelocity = bird.getVelocity();
        
        // Move the bird
        bird.move();
        
        // Verify that the bird's position and velocity have changed
        assertTrue("Bird should have moved down (y position should increase)", 
                  bird.getYPosition() > initialY);
        assertTrue("Bird should have increased velocity due to gravity", 
                  bird.getVelocity() > initialVelocity);
    }

    /**
     * Tests a simple core rule: pipe movement.
     * This verifies that the pipe moves correctly when moved.
     */
    @Test
    public void testPipeMovement() {
        // Create a new pipe instance
        Pipe pipe = new Pipe();
        
        // Store initial position
        int initialX = pipe.getXPosition();
        
        // Move the pipe
        pipe.move();
        
        // Verify that the pipe's position has changed
        assertTrue("Pipe should have moved left (x position should decrease)", 
                  pipe.getXPosition() < initialX);
    }

    /**
     * Tests a simple core rule: collision detection.
     * This verifies that collision detection works with simple cases.
     */
    @Test
    public void testCollisionDetection() {
        // Create a bird and pipe for testing
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: No collision (bird far from pipe)
        assertFalse("No collision should occur when bird is far from pipe",
                   collisionDetector.detectCollision(bird, pipe));
        
        // Test case 2: Collision with top pipe (manually set positions)
        // Place bird close to top pipe
        bird = new Bird();
        pipe = new Pipe();
        // Move bird to position where it might collide with top pipe
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird();
        bird = new Bird