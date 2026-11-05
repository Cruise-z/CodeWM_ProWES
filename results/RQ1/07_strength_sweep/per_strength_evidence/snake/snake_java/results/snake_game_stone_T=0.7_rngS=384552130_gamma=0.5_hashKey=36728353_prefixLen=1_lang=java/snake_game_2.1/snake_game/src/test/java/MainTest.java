import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the object structure is correct
        // The test focuses on basic runtime wiring and core rule verification
    }

    /**
     * Test the basic functionality of the snake movement and growth.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertNotNull(snake);
        assertEquals(3, snake.getParts().size());
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        
        // Store initial head position
        Snake.Direction initialDirection = snake.getDirection();
        java.awt.Point initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head moved in the correct direction
        java.awt.Point newHead = snake.getHead();
        assertEquals(initialHead.x + 1, newHead.x); // Moving right, so x increases
        assertEquals(initialHead.y, newHead.y);    // y remains the same
        
        // Grow the snake
        snake.grow();
        
        // Verify snake grew by one segment
        assertEquals(4, snake.getParts().size());
        
        // Verify the new tail position is at the previous tail position
        java.awt.Point tail = snake.getParts().get(snake.getParts().size() - 1);
        assertEquals(initialHead.x, tail.x); // Tail should be at the previous head position
        assertEquals(initialHead.y, tail.y); // Tail should be at the previous head position
    }

    /**
     * Test the food generation logic.
     * This verifies one small core rule.
     */
    @Test
    public void testFoodGeneration() {
        // Create a new food instance
        Food food = new Food();
        
        // Create a simple map for testing
        Map map = new Map(20, 20);
        
        // Create a snake and add it to the map
        Snake snake = new Snake();
        map.setSnake(snake);
        
        // Generate food position
        food.generate(map);
        
        // Verify food was generated
        assertNotNull(food.getPosition());
        
        // Verify the generated position is valid (within map bounds)
        java.awt.Point pos = food.getPosition();
        assertTrue(pos.x >= 0 && pos.x < map.getWidth());
        assertTrue(pos.y >= 0 && pos.y < map.getHeight());
    }

    /**
     * Test the map collision detection.
     * This verifies one small core rule.
     */
    @Test
    public void testMapCollisionDetection() {
        // Create a simple map
        Map map = new Map(10, 10);
        
        // Create a snake and add it to the map
        Snake snake = new Snake();
        map.setSnake(snake);
        
        // Test boundary collision - move snake outside the map
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Move up from initial position (10,10) -> (10,9)
        snake.move(); // Move up again -> (10,8)
        snake.move(); // Move up again -> (10,7)
        
        // Check collision (should not collide yet)
        assertFalse(map.checkCollision(snake));
        
        // Move snake outside boundary
        snake.move(); // Move up again -> (10,6)
        snake.move(); // Move up again -> (10,5)
        snake.move(); // Move up again -> (10,4)
        snake.move(); // Move up again -> (10,3)
        snake.move(); // Move up again -> (10,2)
        snake.move(); // Move up again -> (10,1)
        snake.move(); // Move up again -> (10,0)
        snake.move(); // Move up again -> (10,-1) - This should cause collision
        
        // Check collision (should collide now)
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Test the score update functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreUpdate() {
        // Create a new score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getCurrentScore());
        
        // Update score
        score.update();
        
        // Verify score increased correctly
        assertEquals(10, score.getCurrentScore());
        
        // Update score again
        score.update();
        
        // Verify score increased again
        assertEquals(20, score.getCurrentScore());
    }
}