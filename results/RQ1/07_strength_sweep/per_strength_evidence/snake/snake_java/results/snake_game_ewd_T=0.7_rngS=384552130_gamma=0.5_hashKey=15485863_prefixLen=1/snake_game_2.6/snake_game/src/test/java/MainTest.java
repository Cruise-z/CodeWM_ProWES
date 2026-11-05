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
        
        // Verify that the game components are not null
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the basic snake movement functionality.
     * This verifies one small core rule: snake movement changes head position.
     */
    @Test
    public void testSnakeMovementChangesHeadPosition() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        
        // Verify that head position has changed (movement occurred)
        assertNotEquals(initialHead[0], newHead[0]);// X coordinate should change
        assertNotEquals(initialHead[1], newHead[1]);// Y coordinate should change
    }

    /**
     * Test that the snake grows when food is consumed.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().length;
        
        // Grow the snake
        snake.grow();
        
        // Get new body size
        int newSize = snake.getBody().length;
        
        // Verify that the snake grew by one segment
        assertEquals(initialSize + 1, newSize);
    }

    /**
     * Test food generation creates a valid position.
     */
    @Test
    public void testFoodGenerationCreatesValidPosition() {
        // Create food and map instances
        Food food = new Food();
        Map map = new Map();
        
        // Generate food
        food.generate(map);
        
        // Get food position
        int[] position = food.getPosition();
        
        // Verify that position is not null
        assertNotNull(position);
        
        // Verify that position contains valid coordinates
        assertEquals(2, position.length);
    }

    /**
     * Test score update increases score correctly.
     */
    @Test
    public void testScoreUpdateIncreasesScore() {
        // Create score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getScore();
        
        // Update score
        score.update();
        
        // Get new score
        int newScore = score.getScore();
        
        // Verify that score increased by 10
        assertEquals(initialScore + 10, newScore);
    }

    /**
     * Test collision detection with map boundaries.
     */
    @Test
    public void testCollisionDetectionWithBoundaries() {
        // Create a snake positioned at boundary
        Snake snake = new Snake();
        
        // Move snake to edge of map (simulate collision)
        // We'll directly modify snake body to test collision
        int[][] boundaryBody = {{0, 0}, {1, 0}, {2, 0}};
        snake.getClass().getDeclaredField("body").setAccessible(true);
        snake.getClass().getDeclaredField("body").set(snake, boundaryBody);
        
        // Create map instance
        Map map = new Map();
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Verify that collision is detected
        assertTrue(collision);
    }
}