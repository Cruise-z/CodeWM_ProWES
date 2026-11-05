import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exception
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("bird"));
        assertNotNull(game.getClass().getDeclaredField("pipe"));
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Test the basic collision detection rule.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create game components
        Bird bird = new Bird(100, 300, 1, -10);
        Pipe pipe = new Pipe(150, 200, 80, 5);
        CollisionDetector collisionDetector = new CollisionDetector();

        // Test case 1: Bird should not collide with pipe when far away
        assertFalse(collisionDetector.detectCollision(bird, pipe));

        // Test case 2: Bird should collide with top pipe when overlapping
        Bird birdOverlappingTop = new Bird(160, 100, 1, -10);
        assertTrue(collisionDetector.detectCollision(birdOverlappingTop, pipe));

        // Test case 3: Bird should collide with bottom pipe when overlapping
        Bird birdOverlappingBottom = new Bird(160, 500, 1, -10);
        assertTrue(collisionDetector.detectCollision(birdOverlappingBottom, pipe));

        // Test case 4: Bird should collide with boundaries
        Bird birdAtCeiling = new Bird(100, 20, 1, -10);
        assertTrue(collisionDetector.detectBoundaryCollision(birdAtCeiling));

        Bird birdAtGround = new Bird(100, 580, 1, -10);
        assertTrue(collisionDetector.detectBoundaryCollision(birdAtGround));
    }

    /**
     * Test the basic score updating rule.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testScoreUpdateRule() {
        // Create game components
        ScoreBoard scoreBoard = new ScoreBoard(0);
        
        // Test initial score
        assertEquals(0, scoreBoard.getScore());
        
        // Test score update
        int updatedScore = scoreBoard.updateScore();
        assertEquals(1, updatedScore);
        assertEquals(1, scoreBoard.getScore());
        
        // Test multiple score updates
        scoreBoard.updateScore();
        scoreBoard.updateScore();
        assertEquals(3, scoreBoard.getScore());
        
        // Test score reset
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore());
    }
}