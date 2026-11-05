/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
package test.java;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import java.util.List;

import org.junit.jupiter.api.Test;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Test class for the Snake game protocol.
 * Verifies that the core components work together correctly.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by creating a game instance and verifying its components.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
    }

    /**
     * Tests one small core rule: snake movement and collision detection.
     * This test verifies that the snake can move and detect collisions properly.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a new snake
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        assertEquals(3, snake.getBody().size());
        
        // Get initial head position
        Point initialHead = snake.getHead();
        assertNotNull(initialHead);
        
        // Move the snake
        snake.move();
        
        // Verify head has moved
        Point newHead = snake.getHead();
        assertNotNull(newHead);
        assertNotEquals(initialHead, newHead);
        
        // Test collision detection with boundaries
        // Create a small map
        Map map = new Map(5, 5);
        
        // Move snake to boundary (should cause collision)
        // First, reset snake to known position
        snake.reset();
        
        // Move snake to the left boundary
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        // Check if snake head is at boundary (should be at x=0)
        Point headAtBoundary = snake.getHead();
        assertTrue(headAtBoundary.x < 0);
        
        // Test collision detection
        boolean collision = map.checkCollision(snake);
        assertTrue(collision);
    }

    /**
     * Tests food generation and consumption.
     * This test verifies that food can be generated and consumed properly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create a new food
        Food food = new Food();
        
        // Create a map
        Map map = new Map(10, 10);
        
        // Create a snake
        Snake snake = new Snake();
        
        // Generate food
        food.generate(map);
        
        // Verify food was generated
        Point foodPos = food.getPosition();
        assertNotNull(foodPos);
        assertFalse(foodPos.x == -1 && foodPos.y == -1); // Invalid position
        
        // Consume food
        food.consume();
        
        // Verify food was consumed
        Point consumedPos = food.getPosition();
        assertEquals(-1, consumedPos.x);
        assertEquals(-1, consumedPos.y);
    }

    /**
     * Tests score updates.
     * This test verifies that scores can be updated correctly.
     */
    @Test
    public void testScoreUpdate() {
        // Create a new score
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getCurrentScore());
        
        // Update score
        score.update(10);
        
        // Verify score was updated
        assertEquals(10, score.getCurrentScore());
        
        // Update score again
        score.update(5);
        
        // Verify score was updated again
        assertEquals(15, score.getCurrentScore());
        
        // Reset score
        score.reset();
        
        // Verify score was reset
        assertEquals(0, score.getCurrentScore());
    }
}