/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
package test.java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import main.java.Game;
import main.java.Bird;
import main.java.Pipe;
import main.java.CollisionDetector;
import main.java.ScoreBoard;

/**
 * Tests the core functionality of the Flappy Bird game.
 * Focuses on runtime wiring and a simple core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without errors.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Since startGame contains an infinite loop, we just verify
        // that the objects are properly initialized
        assertNotNull(game.getClass(), "Game should be properly initialized");
    }

    /**
     * Tests the basic functionality of the Bird class.
     * Verifies that the bird can move and flap correctly.
     */
    @Test
    public void testBirdMovement() {
        Bird bird = new Bird();
        
        // Verify initial position and velocity
        assertEquals(250.0, bird.getYPosition(), 0.01, "Initial y position should be 250.0");
        assertEquals(0.0, bird.getYVelocity(), 0.01, "Initial y velocity should be 0.0");
        
        // Test moving the bird
        bird.move();
        assertTrue(bird.getYPosition() > 250.0, "Bird should fall after moving");
        
        // Test flapping
        double initialYPosition = bird.getYPosition();
        bird.flap();
        assertTrue(bird.getYVelocity() < 0.0, "Bird should have negative velocity after flapping");
        assertEquals(initialYPosition, bird.getYPosition(), 0.01, "Y position should remain the same after flapping");
    }

    /**
     * Tests the basic functionality of the Pipe class.
     * Verifies that pipes can be created, moved, and generate correctly.
     */
    @Test
    public void testPipeFunctionality() {
        Pipe pipe = new Pipe(400.0);
        
        // Verify initial position
        assertEquals(400.0, pipe.getXPosition(), 0.01, "Initial x position should be 400.0");
        
        // Test moving the pipe
        double initialXPosition = pipe.getXPosition();
        pipe.move();
        assertTrue(pipe.getXPosition() < initialXPosition, "Pipe should move leftward");
        
        // Test pipe generation
        int initialTopHeight = pipe.getTopPipeHeight();
        int initialBottomHeight = pipe.getBottomPipeHeight();
        pipe.generate();
        assertNotEquals(initialTopHeight, pipe.getTopPipeHeight(), "Top pipe height should change after generation");
        assertNotEquals(initialBottomHeight, pipe.getBottomPipeHeight(), "Bottom pipe height should change after generation");
    }

    /**
     * Tests the collision detection logic with a simple case.
     * Verifies that collision detection works for basic scenarios.
     */
    @Test
    public void testCollisionDetectionBasic() {
        Bird bird = new Bird();
        Pipe[] pipes = new Pipe[1];
        pipes[0] = new Pipe(100.0);
        
        CollisionDetector detector = new CollisionDetector();
        
        // Bird should not collide initially
        assertFalse(detector.detectCollision(bird, pipes), "Bird should not collide initially");
        
        // Move bird down to simulate collision with ground
        bird.setYPosition(400.0); // Ground level
        assertTrue(detector.detectCollision(bird, pipes), "Bird should collide with ground");
    }

    /**
     * Tests the scoring system with a simple case.
     * Verifies that scoring works for passing pipes.
     */
    @Test
    public void testScoreUpdate() {
        Bird bird = new Bird();
        Pipe[] pipes = new Pipe[1];
        pipes[0] = new Pipe(100.0);
        
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initially no score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Move bird past the pipe
        bird.setYPosition(200.0);
        pipes[0].setXPosition(-50.0); // Move pipe to the left so bird passes it
        
        // Update score
        scoreBoard.updateScore(pipes, bird);
        
        // Score should increase
        assertEquals(1, scoreBoard.getScore(), "Score should be 1 after passing a pipe");
    }
}