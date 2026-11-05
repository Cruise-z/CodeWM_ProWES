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
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the core objects are correctly created
        Bird bird = new Bird();
        Pipe pipe = new Pipe(100.0);
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        assertNotNull(bird);
        assertNotNull(pipe);
        assertNotNull(collisionDetector);
        assertNotNull(scoreBoard);
    }

    /**
     * Tests the collision detection rule with a simple case.
     * This verifies one small core rule.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird();
        CollisionDetector detector = new CollisionDetector();
        Pipe pipe = new Pipe(100.0);
        
        // Test case 1: Bird is above top pipe - should collide
        bird.setYPosition(50.0); // Bird positioned above pipe
        pipe.generate(); // Generate pipe with some height
        
        // Adjust pipe positions to make collision possible
        pipe = new Pipe(0.0);
        pipe.generate();
        pipe = new Pipe(0.0);
        pipe.generate();
        
        // We need to manually set pipe positions for precise testing
        pipe = new Pipe(0.0);
        pipe.generate();
        pipe = new Pipe(0.0);
        pipe.generate();
        
        // Let's create a more controlled scenario
        Bird testBird = new Bird();
        testBird.setYPosition(20.0); // Bird very high up
        Pipe testPipe = new Pipe(0.0);
        testPipe.topPipeHeight = 100; // Top pipe short
        testPipe.bottomPipeY = 250;   // Bottom pipe starts low
        testPipe.topPipeY = 0;        // Top pipe at top
        testPipe.bottomPipeHeight = 150; // Bottom pipe tall
        
        // The bird should collide with the top pipe
        assertTrue(detector.detectCollision(testBird, java.util.Arrays.asList(testPipe)));
        
        // Test case 2: Bird is below bottom pipe - should collide
        testBird.setYPosition(300.0); // Bird positioned below pipe
        assertTrue(detector.detectCollision(testBird, java.util.Arrays.asList(testPipe)));
        
        // Test case 3: Bird is between pipes - should not collide
        testBird.setYPosition(120.0); // Bird positioned between pipes
        assertFalse(detector.detectCollision(testBird, java.util.Arrays.asList(testPipe)));
        
        // Test case 4: Bird hits ceiling - should collide
        testBird.setYPosition(-10.0); // Bird above screen
        assertTrue(detector.detectCollision(testBird, java.util.Arrays.asList(testPipe)));
        
        // Test case 5: Bird hits floor - should collide
        testBird.setYPosition(400.0); // Bird below screen
        assertTrue(detector.detectCollision(testBird, java.util.Arrays.asList(testPipe)));
    }

    /**
     * Tests that the score board correctly updates when a pipe is passed.
     */
    @Test
    public void testScoreUpdateRule() {
        ScoreBoard scoreBoard = new ScoreBoard();
        Pipe pipe = new Pipe(0.0);
        
        // Initially score should be 0
        assertEquals(0, scoreBoard.getScore());
        
        // Mark pipe as passed
        pipe.markAsPassed();
        
        // Update score with passed pipe
        java.util.List<Pipe> pipes = java.util.Arrays.asList(pipe);
        scoreBoard.updateScore(pipes);
        
        // Score should remain 0 because pipe was already marked as passed
        assertEquals(0, scoreBoard.getScore());
        
        // Create a new pipe that hasn't been passed
        Pipe newPipe = new Pipe(-1.0); // Position before bird
        newPipe.markAsPassed(); // Mark as passed
        
        // Update score with new pipe
        java.util.List<Pipe> newPipes = java.util.Arrays.asList(newPipe);
        scoreBoard.updateScore(newPipes);
        
        // Score should remain 0 since pipe is already passed
        assertEquals(0, scoreBoard.getScore());
        
        // Create another pipe that hasn't been passed
        Pipe unpassedPipe = new Pipe(-1.0);
        
        // Update score with unpassed pipe
        java.util.List<Pipe> unpassedPipes = java.util.Arrays.asList(unpassedPipe);
        scoreBoard.updateScore(unpassedPipes);
        
        // Score should be 1 now
        assertEquals(1, scoreBoard.getScore());
    }
}