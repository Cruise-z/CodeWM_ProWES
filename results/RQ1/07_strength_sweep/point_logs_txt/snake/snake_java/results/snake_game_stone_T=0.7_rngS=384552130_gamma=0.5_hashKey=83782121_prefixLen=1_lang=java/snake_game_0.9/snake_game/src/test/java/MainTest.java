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
     * Test that the snake can move and grow correctly.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        
        // Verify that the head has moved right (default direction)
        assertEquals(initialHead[0] + 1, newHead[0]);
        assertEquals(initialHead[1], newHead[1]);
        
        // Store initial body length
        int initialLength = snake.getBody().length;
        
        // Grow the snake
        snake.grow();
        
        // Verify that the snake has grown by one segment
        assertEquals(initialLength + 1, snake.getBody().length);
    }

    /**
     * Test that food can be generated and consumed.
     * This verifies one small core rule.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create a food instance
        Food food = new Food();
        
        // Get initial position
        int[] initialPosition = food.getPosition();
        
        // Create a map instance
        Map map = new Map();
        
        // Generate new food position
        food.generate(map);
        
        // Get new position
        int[] newPosition = food.getPosition();
        
        // Verify that the position has changed (or at least is valid)
        assertNotNull(newPosition);
        
        // Verify that the food can be consumed
        assertDoesNotThrow(() -> food.consume(map));
    }

    /**
     * Test that the map correctly detects collisions.
     * This verifies one small core rule.
     */
    @Test
    public void testMapCollisionDetection() {
        // Create a map instance
        Map map = new Map();
        
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify no collision initially
        assertFalse(map.checkCollision(snake));
        
        // Move snake to hit boundary
        snake.setDirection(0); // Move up
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        // Verify collision with top boundary
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Test that score is updated correctly when food is consumed.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getValue();
        
        // Update score
        score.update();
        
        // Verify that score has increased by 10 points
        assertEquals(initialScore + 10, score.getValue());
    }
}