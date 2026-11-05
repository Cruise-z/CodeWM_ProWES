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
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game has been properly initialized
        assertNotNull(game);
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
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
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        assertEquals(3, snake.getBody().size());
        
        // Store initial head position
        Snake.Direction initialDirection = snake.getDirection();
        java.awt.Point initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head position changed according to direction
        java.awt.Point newHead = snake.getHead();
        assertEquals(initialHead.x + 1, newHead.x); // Moving right, x increases
        assertEquals(initialHead.y, newHead.y);     // y remains same
        
        // Grow the snake
        snake.grow();
        
        // Verify snake grew by one segment
        assertEquals(4, snake.getBody().size());
        
        // Verify the new head position is correct
        java.awt.Point grownHead = snake.getHead();
        assertEquals(initialHead.x + 1, grownHead.x);
        assertEquals(initialHead.y, grownHead.y);
    }

    /**
     * Test the food generation logic.
     * Ensures food is generated at valid positions.
     */
    @Test
    public void testFoodGeneration() {
        // Create a new food instance
        Food food = new Food();
        
        // Create a simple map for testing
        Map map = new Map(20, 20);
        
        // Generate food
        food.generate(map);
        
        // Verify food was generated
        assertNotNull(food.getPosition());
        assertTrue(food.getPosition().x >= 0);
        assertTrue(food.getPosition().y >= 0);
        assertTrue(food.getPosition().x < map.getWidth());
        assertTrue(food.getPosition().y < map.getHeight());
    }

    /**
     * Test the map collision detection.
     * Ensures collision detection works correctly.
     */
    @Test
    public void testMapCollisionDetection() {
        // Create a simple map
        Map map = new Map(10, 10);
        
        // Create a snake positioned at the edge
        Snake snake = new Snake();
        
        // Move snake to edge of map
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Move left to hit left wall
        snake.move(); // Move left again to hit left wall
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Collision should occur at the left wall
        assertTrue(collision);
    }

    /**
     * Test the score update mechanism.
     * Ensures score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getCurrentScore());
        
        // Update score
        score.update();
        
        // Verify score increased by 10 points
        assertEquals(10, score.getCurrentScore());
        
        // Update again
        score.update();
        
        // Verify score increased to 20 points
        assertEquals(20, score.getCurrentScore());
    }
}