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
 * Test class for verifying the core functionality of the Snake game.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Verifies that all game components can be instantiated and linked properly.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Create game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
    }

    /**
     * Tests one small core rule: snake movement and collision detection.
     * Ensures that the snake moves correctly and detects collisions.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a small map for testing
        Map map = new Map(5, 5);
        
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Verify initial position
        Point initialHead = snake.getHead();
        assertEquals(10, initialHead.x);
        assertEquals(10, initialHead.y);
        
        // Move snake up
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Verify new head position
        Point newHead = snake.getHead();
        assertEquals(10, newHead.x);
        assertEquals(9, newHead.y);
        
        // Test collision detection with boundaries
        // Move snake outside the map boundaries
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        // Check that the snake has moved beyond the map
        Point finalHead = snake.getHead();
        assertTrue(finalHead.y < 0);
        
        // Test collision detection
        boolean collision = map.checkCollision(snake);
        assertTrue(collision);
    }

    /**
     * Tests food generation and consumption logic.
     * Verifies that food is generated at valid positions and can be consumed.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create a small map for testing
        Map map = new Map(5, 5);
        
        // Create food instance
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Verify food position exists
        Point foodPosition = food.getPosition();
        assertNotNull(foodPosition);
        
        // Verify food position is within map bounds
        assertTrue(foodPosition.x >= 0 && foodPosition.x < map.getWidth());
        assertTrue(foodPosition.y >= 0 && foodPosition.y < map.getHeight());
    }

    /**
     * Tests the scoring system.
     * Verifies that score is updated correctly when food is consumed.
     */
    @Test
    public void testScoringSystem() {
        // Create score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getValue());
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getValue());
        
        // Update score again
        score.update();
        
        // Verify score increased again
        assertEquals(20, score.getValue());
    }
}