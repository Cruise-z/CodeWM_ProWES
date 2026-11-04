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
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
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
        
        // Verify that the head position has changed
        int[] newHead = snake.getHead();
        assertNotEquals(initialHead[0], newHead[0]);
        assertNotEquals(initialHead[1], newHead[1]);
    }

    /**
     * Test the snake growth functionality when eating food.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body length
        int initialLength = snake.getBody().length;
        
        // Grow the snake
        snake.grow();
        
        // Verify that the body length has increased
        int newLength = snake.getBody().length;
        assertEquals(initialLength + 1, newLength);
    }

    /**
     * Test the food generation does not overlap with snake.
     */
    @Test
    public void testFoodGenerationDoesNotOverlapWithSnake() {
        // Create game components
        Snake snake = new Snake();
        Map map = new Map(20, 20);
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Get food position
        int[] foodPosition = food.getPosition();
        
        // Verify food position is not occupied by snake
        assertFalse(isPositionOccupied(foodPosition[0], foodPosition[1], snake));
    }

    /**
     * Helper method to check if a position is occupied by the snake.
     */
    private boolean isPositionOccupied(int x, int y, Snake snake) {
        int[][] snakeBody = snake.getBody();
        for (int[] segment : snakeBody) {
            if (segment[0] == x && segment[1] == y) {
                return true;
            }
        }
        return false;
    }

    /**
     * Test score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score
        score.update();
        
        // Verify score has increased
        int newScore = score.getCurrentScore();
        assertEquals(initialScore + 10, newScore);
    }

    /**
     * Test map boundary collision detection.
     */
    @Test
    public void testMapBoundaryCollision() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake positioned at the edge
        Snake snake = new Snake();
        
        // Set snake head to edge position
        int[][] body = snake.getBody();
        body[0][0] = -1; // Out of bounds
        body[0][1] = 2;
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Verify collision detected
        assertTrue(collision);
    }
}