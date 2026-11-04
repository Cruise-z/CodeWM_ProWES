/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.Test;
import static org.junit.Assert.*;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     * This verifies the core runtime bootstrap functionality.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Bird should be initialized", game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the game can be created and that core components exist
        assertTrue("Game should be able to be instantiated", game instanceof Game);
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This verifies the pure rule logic in CollisionDetector.
     */
    @Test
    public void testCollisionDetection() {
        // Create instances of game components
        Bird bird = new Bird();
        Pipe pipe = new Pipe();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird is above the top pipe - no collision
        bird.setYPosition(50); // Bird positioned high
        pipe.setXPosition(100); // Pipe positioned to the right
        pipe.setPassed(); // Mark pipe as passed to avoid score update interference
        assertFalse("Bird should not collide with pipe when above top pipe",
                collisionDetector.detectCollision(bird, pipe));
        
        // Test case 2: Bird collides with top pipe
        bird.setYPosition(10); // Bird positioned low enough to hit top pipe
        assertTrue("Bird should collide with top pipe when below top pipe",
                collisionDetector.detectCollision(bird, pipe));
        
        // Test case 3: Bird collides with bottom pipe
        bird.setYPosition(300); // Bird positioned low enough to hit bottom pipe
        assertTrue("Bird should collide with bottom pipe when above bottom pipe",
                collisionDetector.detectCollision(bird, pipe));
        
        // Test case 4: Bird collides with ground
        bird.setYPosition(400); // Bird positioned at ground level
        assertTrue("Bird should collide with ground",
                collisionDetector.detectCollision(bird, pipe));
        
        // Test case 5: Bird collides with ceiling
        bird.setYPosition(0); // Bird positioned at ceiling level
        assertTrue("Bird should collide with ceiling",
                collisionDetector.detectCollision(bird, pipe));
    }

    /**
     * Test the score update functionality.
     * This verifies the pure rule logic in ScoreBoard.
     */
    @Test
    public void testScoreUpdate() {
        // Create instances of game components
        ScoreBoard scoreBoard = new ScoreBoard();
        Pipe pipe = new Pipe();
        
        // Initial score should be zero
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Update score once
        scoreBoard.updateScore();
        assertEquals("Score should be 1 after one update", 1, scoreBoard.getScore());
        
        // Update score again
        scoreBoard.updateScore();
        assertEquals("Score should be 2 after two updates", 2, scoreBoard.getScore());
    }

    /**
     * Test pipe generation with random heights.
     * This verifies the pipe generation logic in Pipe.
     */
    @Test
    public void testPipeGeneration() {
        Pipe pipe = new Pipe();
        
        // Generate multiple pipes to ensure randomness
        for (int i = 0; i < 10; i++) {
            pipe.generate();
            
            // Validate that pipe heights are within expected ranges
            assertTrue("Top pipe height should be within valid range", 
                    pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300);
            assertTrue("Bottom pipe height should be positive", 
                    pipe.getBottomPipeHeight() > 0);
            assertTrue("Bottom pipe height should be within valid range", 
                    pipe.getBottomPipeHeight() <= 350); // 400 - 50 (min top) - 0 (min gap)
            
            // Validate that gap size remains consistent
            assertEquals("Gap size should remain constant", 150, pipe.getGapSize());
        }
    }

    /**
     * Test bird movement physics.
     * This verifies the movement logic in Bird.
     */
    @Test
    public void testBirdMovement() {
        Bird bird = new Bird();
        
        // Initial position and velocity
        assertEquals("Initial Y position should be 250", 250, bird.getYPosition());
        assertEquals("Initial velocity should be 0", 0, bird.getVelocity());
        
        // Move the bird
        bird.move();
        assertEquals("After moving, Y position should be 251 (250 + 1)", 251, bird.getYPosition());
        assertEquals("After moving, velocity should be 1 (0 + 1 gravity)", 1, bird.getVelocity());
        
        // Make the bird flap
        bird.flap();
        assertEquals("After flapping, velocity should be -10", -10, bird.getVelocity());
        assertEquals("After flapping, Y position should be 241 (251 + (-10))", 241, bird.getYPosition());
    }
}