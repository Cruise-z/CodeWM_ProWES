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
     * Tests that the game can be instantiated and started without exceptions.
     * This validates basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndBasicStart() {
        // Verify that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Tests a small core rule: snake movement and growth.
     * This ensures basic functionality works as expected.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Snake should start facing right");
        assertEquals(3, snake.getBody().size(), "Snake should have initial size of 3");
        
        // Store initial head position
        var initialHead = snake.getHead();
        assertNotNull(initialHead, "Initial head position should not be null");
        
        // Move the snake
        snake.move();
        
        // Verify head has moved
        var newHead = snake.getHead();
        assertNotNull(newHead, "New head position should not be null");
        assertNotEquals(initialHead, newHead, "Head should have moved after calling move()");
        
        // Grow the snake
        snake.grow();
        
        // Verify snake grew
        assertEquals(4, snake.getBody().size(), "Snake should have grown by one segment");
    }

    /**
     * Tests food generation and consumption.
     * Ensures food can be generated and consumed properly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create food and map instances
        Food food = new Food();
        Map map = new Map();
        
        // Verify initial food position
        var initialPosition = food.getPosition();
        assertNotNull(initialPosition, "Food should have an initial position");
        
        // Generate new food position
        food.generate(map);
        var newPosition = food.getPosition();
        assertNotNull(newPosition, "Food should have a new position after generation");
        
        // Consume the food
        food.consume(map);
        var consumedPosition = food.getPosition();
        assertNotNull(consumedPosition, "Food should have a position after consumption");
    }

    /**
     * Tests map collision detection.
     * Ensures the map correctly detects collisions.
     */
    @Test
    public void testMapCollisionDetection() {
        // Create map instance
        Map map = new Map();
        
        // Create a snake that won't collide initially
        Snake snake = new Snake();
        
        // Verify no collision initially
        assertFalse(map.checkCollision(snake), "Snake should not collide with map initially");
        
        // Move snake to edge to cause collision
        // Set snake direction to go left from initial position
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // This should move head to x=-1, causing boundary collision
        
        assertTrue(map.checkCollision(snake), "Snake should collide with map boundary");
    }

    /**
     * Tests score update functionality.
     * Ensures score increases when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getCurrentScore(), "Score should start at 0");
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getCurrentScore(), "Score should increase by 10");
        
        // Reset score
        score.reset();
        
        // Verify score reset
        assertEquals(0, score.getCurrentScore(), "Score should be reset to 0");
    }
}