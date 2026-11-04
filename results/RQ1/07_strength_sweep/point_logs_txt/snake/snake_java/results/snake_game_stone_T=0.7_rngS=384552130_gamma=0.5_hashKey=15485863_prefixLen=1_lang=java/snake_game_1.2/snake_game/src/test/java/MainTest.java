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
 * Test class for verifying the core functionality of the Snake game.
 * Tests include basic runtime wiring and a simple core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     */
    @org.junit.jupiter.api.Test
    public void testGameInitialization() {
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
        });
    }

    /**
     * Test that the snake is properly initialized with correct default values.
     */
    @org.junit.jupiter.api.Test
    public void testSnakeInitialization() {
        Snake snake = new Snake();
        assertNotNull(snake);
        
        // Check initial direction
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        
        // Check initial body length
        int[][] body = snake.getBody();
        assertEquals(3, body.length);
        
        // Check initial head position
        int[] head = snake.getHead();
        assertEquals(10, head[0]);
        assertEquals(10, head[1]);
    }

    /**
     * Test that the food is properly initialized and can be generated.
     */
    @org.junit.jupiter.api.Test
    public void testFoodInitialization() {
        Food food = new Food();
        assertNotNull(food);
        
        // Food position should be null initially
        assertNull(food.getPosition());
        
        // Generate food and check position
        Map map = new Map();
        food.generate(map);
        assertNotNull(food.getPosition());
    }

    /**
     * Test that the map is properly initialized with correct dimensions.
     */
    @org.junit.jupiter.api.Test
    public void testMapInitialization() {
        Map map = new Map();
        assertEquals(20, map.getWidth());
        assertEquals(20, map.getHeight());
        
        // Test custom dimensions
        Map customMap = new Map(10, 15);
        assertEquals(10, customMap.getWidth());
        assertEquals(15, customMap.getHeight());
    }

    /**
     * Test that the score is properly initialized and can be updated.
     */
    @org.junit.jupiter.api.Test
    public void testScoreInitialization() {
        Score score = new Score();
        assertEquals(0, score.getCurrentScore());
        
        // Update score and check
        score.update();
        assertEquals(10, score.getCurrentScore());
    }

    /**
     * Test the core rule: snake movement changes head position.
     */
    @org.junit.jupiter.api.Test
    public void testSnakeMovementChangesHeadPosition() {
        Snake snake = new Snake();
        int[] originalHead = snake.getHead().clone();
        
        // Move snake
        snake.move();
        
        // Head position should have changed
        int[] newHead = snake.getHead();
        assertFalse(Arrays.equals(originalHead, newHead));
    }

    /**
     * Test the core rule: snake grows when eating food.
     */
    @org.junit.jupiter.api.Test
    public void testSnakeGrowthWhenEatingFood() {
        Snake snake = new Snake();
        int originalLength = snake.getBody().length;
        
        // Grow snake
        snake.grow();
        
        // Body length should have increased
        assertEquals(originalLength + 1, snake.getBody().length);
    }

    /**
     * Test the core rule: collision detection works with boundaries.
     */
    @org.junit.jupiter.api.Test
    public void testBoundaryCollisionDetection() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake positioned at the boundary
        Snake snake = new Snake();
        
        // Move snake to hit boundary
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 15; i++) {
            snake.move();
        }
        
        // Check for collision
        assertTrue(map.checkCollision(snake));
    }
}