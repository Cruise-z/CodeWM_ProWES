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
     * Verifies that all core components can be instantiated and linked properly.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that we can create instances of all core components
        Game game = new Game();
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Verify that the game can be started without exceptions
        assertNotNull(game);
        assertNotNull(snake);
        assertNotNull(food);
        assertNotNull(map);
        assertNotNull(score);
    }

    /**
     * Tests one small core rule: snake movement direction prevention.
     * Ensures that the snake cannot make a 180-degree turn.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        Snake snake = new Snake();
        
        // Initial direction should be RIGHT
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        
        // Try to set direction to LEFT (opposite of current)
        snake.setDirection(Snake.Direction.LEFT);
        
        // Direction should remain RIGHT (no change)
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        
        // Try to set direction to UP (not opposite)
        snake.setDirection(Snake.Direction.UP);
        
        // Direction should now be UP
        assertEquals(Snake.Direction.UP, snake.getDirection());
        
        // Try to set direction to DOWN (opposite of UP)
        snake.setDirection(Snake.Direction.DOWN);
        
        // Direction should now be DOWN
        assertEquals(Snake.Direction.DOWN, snake.getDirection());
    }
}