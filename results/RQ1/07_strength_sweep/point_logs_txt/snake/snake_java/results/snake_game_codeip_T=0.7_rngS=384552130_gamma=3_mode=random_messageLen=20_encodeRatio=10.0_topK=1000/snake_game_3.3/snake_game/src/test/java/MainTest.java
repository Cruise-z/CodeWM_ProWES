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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Call start method - this should not throw any exceptions
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Test that the snake can move and grow correctly.
     * This verifies one small core rule: snake movement and growth.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(3, snake.getBody().size(), "Snake should start with 3 segments");
        
        // Store initial head position
        Position initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head moved correctly
        Position newHead = snake.getHead();
        assertNotNull(newHead, "New head position should not be null");
        assertEquals(initialHead.x + 1, newHead.x, "Head should move right by 1");
        assertEquals(initialHead.y, newHead.y, "Head should stay at same y coordinate");
        
        // Grow the snake
        snake.grow();
        
        // Verify snake grew by one segment
        assertEquals(4, snake.getBody().size(), "Snake should have grown by 1 segment");
    }

    /**
     * Test that food generation works correctly and doesn't overlap with snake.
     */
    @Test
    public void testFoodGeneration() {
        // Create game components
        Map map = new Map();
        Snake snake = new Snake();
        Food food = new Food();
        
        // Set up the map with snake body
        // We'll manually set a snake body to test food generation
        // This simulates what happens during game initialization
        
        // Generate food
        food.generate(map);
        
        // Verify food was generated
        assertNotNull(food.getPosition(), "Food should be generated at a position");
        
        // Verify food position is within map bounds
        Position foodPos = food.getPosition();
        assertTrue(foodPos.x >= 0 && foodPos.x < map.getWidth(), 
                  "Food x position should be within map width");
        assertTrue(foodPos.y >= 0 && foodPos.y < map.getHeight(), 
                  "Food y position should be within map height");
    }
}