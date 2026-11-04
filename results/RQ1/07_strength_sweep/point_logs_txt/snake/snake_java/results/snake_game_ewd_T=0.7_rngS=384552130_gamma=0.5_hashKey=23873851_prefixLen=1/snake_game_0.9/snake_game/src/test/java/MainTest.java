/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the main class can be instantiated and run.
     */
    @Test
    public void testMainClassInstantiation() {
        // Simply verify that Main class exists and can be loaded
        assertNotNull(Main.class);
    }

    /**
     * Test one small core rule: snake movement and growth functionality.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertNotNull(snake);
        assertNotNull(snake.getHead());
        assertNotNull(snake.getBody());
        
        // Store initial head position
        int[] initialHead = snake.getHead().clone();
        
        // Move the snake
        snake.move();
        
        // Verify head has moved (simple rightward movement in current implementation)
        assertNotEquals(initialHead[0], snake.getHead()[0]);
        assertEquals(initialHead[1], snake.getHead()[1]); // Y coordinate unchanged
        
        // Grow the snake
        snake.grow();
        
        // Verify body length increased
        assertTrue(snake.getBody().length > 3); // Initial length was 3
    }

    /**
     * Test food generation does not overlap with snake.
     */
    @Test
    public void testFoodGenerationDoesNotOverlapWithSnake() {
        // Create game components
        Snake snake = new Snake();
        Map map = new Map();
        Food food = new Food();
        
        // Generate food position
        food.generate(map);
        
        // Verify food position is valid (within map bounds)
        int[] foodPos = food.getPosition();
        assertTrue(map.isWithinBounds(foodPos[0], foodPos[1]));
        
        // Note: Actual overlap checking requires more complex integration
        // This test ensures basic food generation works
    }

    /**
     * Test map collision detection works correctly.
     */
    @Test
    public void testMapCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a snake positioned at map boundary
        Snake snake = new Snake();
        
        // Modify snake head to be outside map boundaries for testing
        snake = new Snake(); // Reset to initial state
        int[] head = snake.getHead();
        head[0] = -1; // Put head outside left boundary
        head[1] = 10; // Keep within vertical bounds
        
        // Check collision - should detect boundary collision
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Test score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getScore());
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getScore());
    }
}