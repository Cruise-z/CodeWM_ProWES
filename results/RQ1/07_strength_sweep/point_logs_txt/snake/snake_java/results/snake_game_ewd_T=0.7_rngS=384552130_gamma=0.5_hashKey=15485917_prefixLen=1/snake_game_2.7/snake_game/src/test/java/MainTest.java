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
 * Test class for the Snake game protocol compliance.
 * Ensures proper runtime wiring and core rule functionality.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by creating game components and verifying they can be instantiated.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that all core components can be instantiated
        Game game = new Game();
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Verify that the game can be started without throwing exceptions
        assertDoesNotThrow(() -> game.start());
        
        // Verify that the snake can be reset
        assertDoesNotThrow(() -> snake.reset());
        
        // Verify that the food can be generated
        assertDoesNotThrow(() -> food.generate(map));
        
        // Verify that the map can check collisions
        assertDoesNotThrow(() -> map.checkCollision(snake));
        
        // Verify that the score can be updated
        assertDoesNotThrow(() -> score.update(10));
    }

    /**
     * Tests one small core rule: snake movement direction validation.
     * Ensures that the snake cannot make 180-degree turns.
     */
    @Test
    public void testSnakeDirectionValidation() {
        Snake snake = new Snake();
        
        // Initially the snake should be facing right
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        
        // Try to turn left (valid)
        snake.setDirection(Snake.Direction.LEFT);
        assertEquals(Snake.Direction.LEFT, snake.getDirection());
        
        // Try to turn right (invalid - 180-degree turn)
        snake.setDirection(Snake.Direction.RIGHT);
        assertEquals(Snake.Direction.LEFT, snake.getDirection()); // Should remain left
        
        // Try to turn up (valid)
        snake.setDirection(Snake.Direction.UP);
        assertEquals(Snake.Direction.UP, snake.getDirection());
        
        // Try to turn down (invalid - 180-degree turn)
        snake.setDirection(Snake.Direction.DOWN);
        assertEquals(Snake.Direction.UP, snake.getDirection()); // Should remain up
    }
}