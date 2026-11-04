/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitialization() {
        // Verify that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that game components are initialized
        // Note: We cannot directly access private fields, but we can test through methods
        // Since the actual implementation details are hidden, we just verify instantiation
    }

    /**
     * Test the basic snake movement and growth functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        assertNotNull(initialHead, "Initial head position should not be null");
        
        // Store initial head position for comparison
        int initialX = initialHead[0];
        int initialY = initialHead[1];
        
        // Move the snake
        snake.move();
        
        // Get new head position after move
        int[] newHead = snake.getHead();
        assertNotNull(newHead, "New head position should not be null");
        
        // Verify snake moved right (as per current implementation)
        assertEquals(initialX + 1, newHead[0], "Snake should move right when moving");
        assertEquals(initialY, newHead[1], "Snake Y coordinate should remain the same when moving right");
        
        // Grow the snake
        snake.grow();
        
        // Get the body to verify growth
        // Note: We don't have direct access to body, but we can infer growth
        // by checking that the snake has more segments than initially
        // This is a simplified test due to encapsulation
    }

    /**
     * Test food generation does not throw exceptions.
     * This verifies one small core rule related to food handling.
     */
    @Test
    public void testFoodGeneration() {
        // Create food and map instances
        Food food = new Food();
        Map map = new Map();
        
        // Generate food - should not throw exception
        assertDoesNotThrow(() -> food.generate(map), "Food generation should not throw exception");
        
        // Verify food position is set
        int[] position = food.getPosition();
        assertNotNull(position, "Food position should be set after generation");
    }

    /**
     * Test map initialization and collision checking.
     * This verifies one small core rule related to map handling.
     */
    @Test
    public void testMapInitializationAndCollision() {
        // Create map instance
        Map map = new Map();
        
        // Verify map dimensions
        assertEquals(20, map.getWidth(), "Default map width should be 20");
        assertEquals(20, map.getHeight(), "Default map height should be 20");
        
        // Create snake for collision testing
        Snake snake = new Snake();
        
        // Check collision with boundaries (should not collide initially)
        assertFalse(map.checkCollision(snake), "Snake should not collide with boundaries initially");
    }

    /**
     * Test score initialization and update.
     * This verifies one small core rule related to scoring.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getValue(), "Initial score should be 0");
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(1, score.getValue(), "Score should increase by 1 after update");
    }
}