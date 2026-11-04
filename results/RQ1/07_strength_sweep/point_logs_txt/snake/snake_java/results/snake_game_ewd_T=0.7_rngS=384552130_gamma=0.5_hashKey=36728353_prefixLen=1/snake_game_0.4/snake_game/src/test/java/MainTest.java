/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
package test.java;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Test class for the Snake game protocol.
 * Ensures proper initialization and basic functionality of core components.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by creating game components and verifying their initialization.
     */
    @org.junit.jupiter.api.Test
    public void testBasicRuntimeWiring() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Verify components are properly initialized
        assertNotNull(snake);
        assertNotNull(food);
        assertNotNull(map);
        assertNotNull(score);
        
        // Verify snake has initial body
        assertNotNull(snake.getBody());
        assertTrue(snake.getBody().length > 0);
        
        // Verify map dimensions
        assertEquals(20, map.getWidth());
        assertEquals(20, map.getHeight());
        
        // Verify initial score
        assertEquals(0, score.getValue());
    }

    /**
     * Tests one small core rule: snake movement and collision detection.
     */
    @org.junit.jupiter.api.Test
    public void testSnakeMovementAndCollision() {
        // Create game components
        Snake snake = new Snake();
        Map map = new Map();
        
        // Verify initial snake position
        int[] initialHead = snake.getHead();
        assertEquals(10, initialHead[0]); // Starting x position
        assertEquals(10, initialHead[1]); // Starting y position
        
        // Move snake right
        snake.setDirection(1); // Right
        snake.move();
        
        // Verify head moved correctly
        int[] newHead = snake.getHead();
        assertEquals(11, newHead[0]); // Head moved right
        assertEquals(10, newHead[1]); // Y position unchanged
        
        // Test collision detection with boundaries
        // Move snake to edge
        snake.setDirection(3); // Left
        snake.move(); // Move back to center
        snake.setDirection(0); // Up
        snake.move(); // Move up to top boundary
        snake.move(); // Move up again to hit boundary
        
        // Verify collision detection works
        assertTrue(map.checkCollision(snake));
    }
}