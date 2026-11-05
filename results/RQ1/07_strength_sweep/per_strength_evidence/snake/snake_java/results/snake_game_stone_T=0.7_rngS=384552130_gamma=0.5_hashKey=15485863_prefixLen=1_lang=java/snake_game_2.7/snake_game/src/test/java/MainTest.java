/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Test that we can call start without throwing exceptions
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Test the basic snake movement functionality.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        
        // Verify that head position has changed (snake moved right by default)
        assertEquals(initialHead[0] + 1, newHead[0]);
        assertEquals(initialHead[1], newHead[1]);
    }

    /**
     * Test the snake growth functionality.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body length
        int initialLength = snake.getBody().length;
        
        // Grow the snake
        snake.grow();
        
        // Get new body length
        int newLength = snake.getBody().length;
        
        // Verify that snake grew by one segment
        assertEquals(initialLength + 1, newLength);
    }

    /**
     * Test food generation.
     */
    @Test
    public void testFoodGeneration() {
        // Create food and map instances
        Food food = new Food();
        Map map = new Map();
        
        // Generate food
        food.generate(map);
        
        // Verify that food position is set
        assertNotNull(food.getPosition());
    }

    /**
     * Test collision detection with map boundaries.
     */
    @Test
    public void testBoundaryCollision() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake positioned at the boundary
        Snake snake = new Snake();
        
        // Move snake to the edge
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // This should put snake at boundary
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Verify collision is detected
        assertTrue(collision);
    }

    /**
     * Test score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getValue();
        
        // Update score
        score.update();
        
        // Get new score
        int newScore = score.getValue();
        
        // Verify score increased by one
        assertEquals(initialScore + 1, newScore);
    }
}