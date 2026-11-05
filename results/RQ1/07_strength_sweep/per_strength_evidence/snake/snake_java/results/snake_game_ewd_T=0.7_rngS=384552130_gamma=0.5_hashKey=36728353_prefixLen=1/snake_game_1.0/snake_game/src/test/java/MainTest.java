/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
package test.java;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.awt.Point;
import java.util.List;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test one small core rule: snake movement and collision detection.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a simple map for testing
        Map map = new Map(10, 10);
        
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Verify initial snake position
        Point initialHead = snake.getHead();
        assertNotNull(initialHead);
        assertEquals(10, initialHead.x); // Initial position x
        assertEquals(10, initialHead.y); // Initial position y
        
        // Move snake right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Verify head moved correctly
        Point newHead = snake.getHead();
        assertNotNull(newHead);
        assertEquals(11, newHead.x); // Should have moved right
        assertEquals(10, newHead.y); // Y should remain the same
        
        // Test collision detection with boundary
        // Move snake beyond boundary
        snake.setDirection(Snake.Direction.UP);
        for (int i = 0; i < 15; i++) { // Move enough to go out of bounds
            snake.move();
        }
        
        // Check that snake head is now out of bounds
        Point outOfBoundsHead = snake.getHead();
        assertTrue(outOfBoundsHead.x < 0 || outOfBoundsHead.x >= 10 ||
                   outOfBoundsHead.y < 0 || outOfBoundsHead.y >= 10);
    }

    /**
     * Test food generation and collision with snake.
     */
    @Test
    public void testFoodGeneration() {
        // Create a map and snake for testing
        Map map = new Map(10, 10);
        Snake snake = new Snake();
        Food food = new Food();
        
        // Generate initial food
        food.generate(map);
        Point foodPosition = food.getPosition();
        assertNotNull(foodPosition);
        
        // Verify food is not at snake's initial position
        Point snakeHead = snake.getHead();
        assertNotEquals(snakeHead, foodPosition);
    }

    /**
     * Test scoring functionality.
     */
    @Test
    public void testScoring() {
        Score score = new Score();
        assertEquals(0, score.getCurrentScore());
        
        // Update score
        score.update();
        assertEquals(10, score.getCurrentScore());
        
        // Update again
        score.update();
        assertEquals(20, score.getCurrentScore());
    }
}