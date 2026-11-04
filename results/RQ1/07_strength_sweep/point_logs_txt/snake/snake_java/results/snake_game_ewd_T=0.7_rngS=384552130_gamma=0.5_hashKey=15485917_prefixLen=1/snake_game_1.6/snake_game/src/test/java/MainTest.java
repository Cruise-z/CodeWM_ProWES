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
        // Create a snake instance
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
        
        // Move snake outside boundaries
        // First, reset snake to a known position near boundary
        snake.reset();
        // Move left 10 times to get near left boundary
        for (int i = 0; i < 10; i++) {
            snake.setDirection(Snake.Direction.LEFT);
            snake.move();
        }
        
        // Check if collision occurs with left boundary
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Tests food generation and consumption.
     * This verifies that food can be generated and consumed properly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create food instance
        Food food = new Food();
        
        // Create a map for food generation
        Map map = new Map(10, 10);
        
        // Generate food
        food.generate(map);
        
        // Verify food position is set
        Point foodPos = food.getPosition();
        assertNotNull(foodPos);
        
        // Consume food
        food.consume();
        
        // Verify food was consumed (set to invalid position)
        Point consumedPos = food.getPosition();
        assertEquals(-1, consumedPos.x);
        assertEquals(-1, consumedPos.y);
    }

    /**
     * Tests score updates.
     * This verifies that the score system works correctly.
     */
    @Test
    public void testScoreUpdates() {
        // Create score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getCurrentScore());
        
        // Update score
        score.update(10);
        
        // Verify score increased
        assertEquals(10, score.getCurrentScore());
        
        // Update again
        score.update(5);
        
        // Verify score increased further
        assertEquals(15, score.getCurrentScore());
        
        // Reset score
        score.reset();
        
        // Verify score reset
        assertEquals(0, score.getCurrentScore());
    }
}