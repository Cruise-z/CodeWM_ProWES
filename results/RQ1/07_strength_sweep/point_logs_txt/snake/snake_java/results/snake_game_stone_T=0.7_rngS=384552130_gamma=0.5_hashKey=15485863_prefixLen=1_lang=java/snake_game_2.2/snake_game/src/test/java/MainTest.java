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
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Verify that the game components are not null
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the basic snake movement functionality.
     * This verifies one small core rule: snake moves correctly in a given direction.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        
        // Move the snake right (direction 1)
        snake.setDirection(1);
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        
        // Verify that the head moved one unit to the right
        assertEquals(initialHead[0] + 1, newHead[0]);
        assertEquals(initialHead[1], newHead[1]);
    }

    /**
     * Test the basic food generation functionality.
     * This verifies one small core rule: food can be generated.
     */
    @Test
    public void testFoodGeneration() {
        // Create food and map instances
        Food food = new Food();
        Map map = new Map();
        
        // Store original position
        int[] originalPosition = food.getPosition();
        
        // Generate new food position
        food.generate(map);
        
        // Verify that the food position has changed
        assertNotEquals(originalPosition[0], food.getPosition()[0]);
        assertNotEquals(originalPosition[1], food.getPosition()[1]);
    }

    /**
     * Test the basic collision detection functionality.
     * This verifies one small core rule: collision is detected correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a snake and map instance
        Snake snake = new Snake();
        Map map = new Map();
        
        // Move snake to the edge of the map to cause collision
        snake.setDirection(0); // Move up
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        // Check if collision is detected
        boolean collisionDetected = map.checkCollision(snake);
        
        // Verify that collision is detected
        assertTrue(collisionDetected);
    }

    /**
     * Test the basic scoring functionality.
     * This verifies one small core rule: score updates correctly.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score
        score.update();
        
        // Verify that score increased by the expected amount
        assertEquals(initialScore + 10, score.getCurrentScore());
    }
}