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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we at least verify that the object structure is correct
        // by accessing some of its components through the public interface
        // (though Game itself has no public getters, we can still verify it exists)
    }

    /**
     * Test that the snake can move and grow correctly.
     * This verifies one small core rule related to snake behavior.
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
        
        // Verify the snake moved in the correct direction
        java.awt.Point newHead = snake.getHead();
        assertEquals(initialHead.x + 1, newHead.x); // Moving right
        assertEquals(initialHead.y, newHead.y);
        
        // Grow the snake
        snake.grow();
        
        // Verify the snake grew by one segment
        assertEquals(4, snake.getParts().size());
        
        // Try changing direction
        snake.setDirection(Snake.Direction.UP);
        assertEquals(Snake.Direction.UP, snake.getDirection());
        
        // Try to set invalid direction (should not change)
        snake.setDirection(Snake.Direction.DOWN); // This should be ignored to prevent 180 turn
        assertEquals(Snake.Direction.UP, snake.getDirection());
    }

    /**
     * Test that food generation works correctly.
     * This verifies one small core rule related to food behavior.
     */
    @Test
    public void testFoodGeneration() {
        // Create a new food instance
        Food food = new Food();
        
        // Create a simple map for testing
        Map map = new Map();
        
        // Verify initial state
        assertNotNull(food);
        
        // Generate food position
        food.generate(map);
        
        // Verify food was positioned
        assertNotNull(food.getPosition());
    }

    /**
     * Test that the map can detect collisions.
     * This verifies one small core rule related to map/collision detection.
     */
    @Test
    public void testMapCollisionDetection() {
        // Create a simple map
        Map map = new Map();
        
        // Create a snake at the center
        Snake snake = new Snake();
        
        // Verify initial state
        assertNotNull(map);
        assertNotNull(snake);
        
        // Check that no collision occurs initially
        assertFalse(map.checkCollision(snake));
    }

    /**
     * Test that score updates correctly.
     * This verifies one small core rule related to scoring.
     */
    @Test
    public void testScoreUpdate() {
        // Create a new score instance
        Score score = new Score();
        
        // Verify initial state
        assertEquals(0, score.getCurrentScore());
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getCurrentScore());
        
        // Update again
        score.update();
        
        // Verify score increased again
        assertEquals(20, score.getCurrentScore());
    }
}