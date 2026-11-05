import org.junit.Test;
import static org.junit.Assert.*;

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
        // Create a new game instance - this verifies basic runtime wiring
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull("Bird should not be null", game.getBird());
        assertNotNull("Pipe should not be null", game.getPipe());
        assertNotNull("CollisionDetector should not be null", game.getCollisionDetector());
        assertNotNull("ScoreBoard should not be null", game.getScoreBoard());
        
        // Verify default values are set correctly
        assertEquals("Default width should be 400", 400, game.getWidth());
        assertEquals("Default height should be 600", 600, game.getHeight());
    }

    /**
     * Tests one small core rule: collision detection between bird and pipe.
     * This verifies the pure rule implementation in CollisionDetector.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird(100, 300, 0.5, -10.0);
        Pipe pipe = new Pipe(150, 150, 3, 80, 500);
        CollisionDetector collisionDetector = new CollisionDetector(34, 24);
        
        // Test case 1: Bird should not collide with pipe when far away
        assertFalse("Bird should not collide with pipe when far away",
                   collisionDetector.detectCollision(bird, pipe));
        
        // Test case 2: Move bird to overlap with pipe
        bird.setYPosition(250); // Move bird down to potentially collide
        assertTrue("Bird should collide with pipe when overlapping",
                  collisionDetector.detectCollision(bird, pipe));
        
        // Test case 3: Move bird to avoid collision
        bird.setYPosition(100); // Move bird up to avoid collision
        assertFalse("Bird should not collide with pipe when not overlapping",
                   collisionDetector.detectCollision(bird, pipe));
    }

    /**
     * Tests the score update functionality.
     * Verifies the pure rule implementation in ScoreBoard.
     */
    @Test
    public void testScoreUpdateRule() {
        // Create score board
        ScoreBoard scoreBoard = new ScoreBoard(0);
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score was incremented
        assertEquals("Score should be 1 after update", 1, scoreBoard.getScore());
        
        // Update score again
        scoreBoard.updateScore();
        
        // Verify score was incremented again
        assertEquals("Score should be 2 after second update", 2, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        
        // Verify score was reset
        assertEquals("Score should be 0 after reset", 0, scoreBoard.getScore());
    }
}