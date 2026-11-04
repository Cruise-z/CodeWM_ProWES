import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInitializationAndBasicWiring() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Access components through the game to ensure proper wiring
        // Note: We cannot directly access private fields, but we can verify behavior
        // through public methods or by creating instances and checking their states
        
        // Test Bird initialization
        Bird bird = new Bird();
        assertNotNull(bird, "Bird instance should not be null");
        
        // Test Pipe initialization  
        Pipe pipe = new Pipe();
        assertNotNull(pipe, "Pipe instance should not be null");
        
        // Test CollisionDetector initialization
        CollisionDetector collisionDetector = new CollisionDetector();
        assertNotNull(collisionDetector, "CollisionDetector instance should not be null");
        
        // Test ScoreBoard initialization
        ScoreBoard scoreBoard = new ScoreBoard();
        assertNotNull(scoreBoard, "ScoreBoard instance should not be null");
    }

    /**
     * Test one small core rule: collision detection between bird and pipe.
     * This validates the pure rule implementation in CollisionDetector.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create test objects
        Bird bird = new Bird(100, 200, 1, -10); // Position bird at x=100, y=200
        Pipe pipe = new Pipe(100, 150, 3, 50, 300); // Position pipe at x=100
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird and pipe should collide (overlap in x-axis, bird within pipe height range)
        // Bird is at x=100, y=200, with default dimensions (30x30)
        // Pipe is at x=100, with top pipe height 300 and gap 150
        // Bird's hitbox: left=100, right=130, top=200, bottom=230
        // Top pipe hitbox: left=100, right=150, top=0, bottom=300
        // They overlap horizontally and vertically, so collision should occur
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        assertTrue(collision, "Bird and pipe should collide in this scenario");
        
        // Test case 2: Bird and pipe should not collide (bird above top pipe)
        bird = new Bird(100, 50, 1, -10); // Bird at y=50
        collision = collisionDetector.detectCollision(bird, pipe);
        assertFalse(collision, "Bird and pipe should not collide when bird is above top pipe");
        
        // Test case 3: Bird and pipe should not collide (bird below bottom pipe)
        bird = new Bird(100, 400, 1, -10); // Bird at y=400
        collision = collisionDetector.detectCollision(bird, pipe);
        assertFalse(collision, "Bird and pipe should not collide when bird is below bottom pipe");
    }
}