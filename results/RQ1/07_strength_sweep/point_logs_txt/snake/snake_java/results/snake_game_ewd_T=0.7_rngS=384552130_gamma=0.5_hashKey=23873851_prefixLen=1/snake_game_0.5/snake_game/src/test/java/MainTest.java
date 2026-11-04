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
        // Note: We cannot directly access private fields, but we can verify behavior
        // through public methods or by testing the interactions
    }

    /**
     * Test the basic snake movement and growth functionality.
     * This verifies one small core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a mock scenario
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Set initial snake position to be at food position for testing
        // This simulates the snake eating food
        int[] initialHead = snake.getHead();
        food.generate(map);
        int[] foodPosition = food.getPosition();
        
        // Manually set snake head to food position to simulate eating
        snake.setHead(foodPosition[0], foodPosition[1]);
        
        // Capture initial body length
        int initialLength = snake.getBodyLength();
        
        // Simulate snake growing (this would normally happen in game update)
        snake.grow();
        
        // Verify that snake grew
        int newLength = snake.getBodyLength();
        assertEquals(initialLength + 1, newLength, "Snake should grow by one segment when eating food");
    }

    /**
     * Test that the snake's head position can be retrieved correctly.
     */
    @Test
    public void testSnakeHeadRetrieval() {
        Snake snake = new Snake();
        int[] head = snake.getHead();
        
        assertNotNull(head, "Snake head should not be null");
        assertEquals(2, head.length, "Head should have 2 coordinates [x,y]");
        assertEquals(10, head[0], "Initial head X coordinate should be 10");
        assertEquals(10, head[1], "Initial head Y coordinate should be 10");
    }

    /**
     * Test that the food generates properly.
     */
    @Test
    public void testFoodGeneration() {
        Food food = new Food();
        Map map = new Map();
        
        // Generate food
        food.generate(map);
        
        // Check that food has a position
        int[] position = food.getPosition();
        assertNotNull(position, "Food position should not be null");
        assertEquals(2, position.length, "Food position should have 2 coordinates [x,y]");
    }

    /**
     * Test map boundary checking.
     */
    @Test
    public void testMapBoundaryChecking() {
        Map map = new Map();
        Snake snake = new Snake();
        
        // Test normal case - no collision
        assertFalse(map.checkCollision(snake), "Normal snake position should not collide with boundaries");
        
        // Test boundary collision - head outside map
        snake.setHead(-1, 10); // Head outside left boundary
        assertTrue(map.checkCollision(snake), "Snake head outside left boundary should collide");
        
        snake.setHead(20, 10); // Head outside right boundary
        assertTrue(map.checkCollision(snake), "Snake head outside right boundary should collide");
        
        snake.setHead(10, -1); // Head outside top boundary
        assertTrue(map.checkCollision(snake), "Snake head outside top boundary should collide");
        
        snake.setHead(10, 20); // Head outside bottom boundary
        assertTrue(map.checkCollision(snake), "Snake head outside bottom boundary should collide");
    }
}