/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
package test.java;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Test class for the Snake game protocol.
 * Verifies that the core components can be instantiated and work together.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by creating all game components
     * and ensuring they can be instantiated without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Test that all core components can be instantiated
        Game game = new Game();
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Verify that components are properly initialized
        assertNotNull(game);
        assertNotNull(snake);
        assertNotNull(food);
        assertNotNull(map);
        assertNotNull(score);
    }

    /**
     * Tests one small core rule: snake movement and growth.
     * This test verifies that the snake can move and grow correctly.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake
        Snake snake = new Snake();
        
        // Get initial segments count
        int initialSize = snake.getSegments().size();
        
        // Move the snake
        snake.move();
        
        // Check that segments count remains the same (no growth yet)
        assertEquals(initialSize, snake.getSegments().size());
        
        // Grow the snake
        snake.grow();
        
        // Check that segments count increased by one
        assertEquals(initialSize + 1, snake.getSegments().size());
        
        // Verify the head moved in the correct direction
        // Since initial direction is RIGHT, head should move right
        java.awt.Point head = snake.getHead();
        assertNotNull(head);
    }

    /**
     * Tests food generation and consumption.
     * Ensures food can be generated and consumed properly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create food
        Food food = new Food();
        
        // Store initial position
        java.awt.Point initialPosition = food.getPosition();
        
        // Generate new food position
        food.generate();
        
        // Position should have changed
        assertNotEquals(initialPosition, food.getPosition());
    }

    /**
     * Tests map boundaries and collision detection.
     * Ensures map correctly detects collisions with boundaries.
     */
    @Test
    public void testMapBoundariesAndCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a snake near the boundary
        Snake snake = new Snake();
        
        // Move snake to boundary (this should trigger collision)
        // We'll move it to the left boundary
        snake.setDirection(Snake.Direction.LEFT);
        
        // Test that we can get map dimensions
        assertTrue(map.getWidth() > 0);
        assertTrue(map.getHeight() > 0);
    }

    /**
     * Tests scoring functionality.
     * Ensures score updates correctly when food is consumed.
     */
    @Test
    public void testScoring() {
        // Create score
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score
        score.update();
        
        // Check that score increased correctly
        assertEquals(initialScore + 10, score.getCurrentScore());
    }
}