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
        
        // Test that the game can be started (no exceptions thrown)
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Test the basic snake movement functionality.
     * This verifies one small core rule: snake moves in the correct direction.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        
        // Store initial position for comparison
        int initialX = initialHead[0];
        int initialY = initialHead[1];
        
        // Move the snake right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        
        // Verify that the snake moved right (x-coordinate increased)
        assertEquals(initialX + 1, newHead[0]);
        assertEquals(initialY, newHead[1]);
        
        // Move the snake up
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Get new head position
        newHead = snake.getHead();
        
        // Verify that the snake moved up (y-coordinate decreased)
        assertEquals(initialX + 1, newHead[0]);
        assertEquals(initialY - 1, newHead[1]);
    }

    /**
     * Test the food generation does not overlap with snake.
     */
    @Test
    public void testFoodGenerationNoOverlap() {
        // Create game components
        Snake snake = new Snake();
        Map map = new Map(20, 20);
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Get food position
        int[] foodPos = food.getPosition();
        
        // Check that food position is not overlapping with snake
        assertFalse(snake.getBody()[0][0] == foodPos[0] && snake.getBody()[0][1] == foodPos[1]);
    }

    /**
     * Test score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create game components
        Score score = new Score();
        int initialScore = score.getPoints();
        
        // Update score (simulate eating food)
        score.update();
        
        // Verify score increased by 10
        assertEquals(initialScore + 10, score.getPoints());
    }
}