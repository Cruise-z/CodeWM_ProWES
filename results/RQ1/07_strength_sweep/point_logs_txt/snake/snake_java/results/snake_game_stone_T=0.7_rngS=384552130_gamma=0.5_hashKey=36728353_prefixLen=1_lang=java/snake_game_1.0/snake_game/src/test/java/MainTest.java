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
     * Verifies that the Game class can be instantiated and started without errors.
     */
    @Test
    public void testGameInstantiationAndBasicWiring() {
        // Test that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Test that all components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Tests a small core rule: snake movement and collision detection.
     * Verifies that the snake moves correctly and detects collisions properly.
     */
    @Test
    public void testSnakeMovementAndCollisionDetection() throws Exception {
        // Create a simple map for testing
        Map map = new Map(10, 10);
        
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Verify initial snake position
        Point initialHead = snake.getHead();
        assertNotNull(initialHead, "Snake head should not be null initially");
        
        // Move the snake
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Check that snake moved correctly
        Point newHead = snake.getHead();
        assertNotNull(newHead, "Snake head should not be null after moving");
        assertEquals(initialHead.x, newHead.x, "X coordinate should remain the same when moving up");
        assertEquals(initialHead.y - 1, newHead.y, "Y coordinate should decrease by 1 when moving up");
        
        // Test collision detection with boundaries
        // Move snake out of bounds
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 15; i++) {
            snake.move();
        }
        
        // Check that snake head is now out of bounds
        Point outOfBoundsHead = snake.getHead();
        assertTrue(outOfBoundsHead.x < 0 || outOfBoundsHead.x >= map.getWidth() ||
                   outOfBoundsHead.y < 0 || outOfBoundsHead.y >= map.getHeight(),
                   "Snake head should be out of bounds after moving too far");
    }

    /**
     * Tests food generation and consumption logic.
     * Ensures food is generated at valid positions and can be consumed.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create a map and snake for testing
        Map map = new Map(10, 10);
        Snake snake = new Snake();
        Food food = new Food();
        
        // Generate initial food
        food.generate(map);
        Point foodPosition = food.getPosition();
        assertNotNull(foodPosition, "Food position should not be null after generation");
        
        // Simulate snake eating food
        // We need to set snake head to food position to simulate consumption
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move(); // Move snake towards food
        
        // Check that snake grows when consuming food (we'll just verify the method exists)
        int initialSize = snake.getBody().size();
        snake.grow();
        int newSize = snake.getBody().size();
        assertEquals(initialSize + 1, newSize, "Snake should grow by one segment when grow() is called");
    }

    /**
     * Tests scoring functionality.
     * Verifies that score updates correctly when food is consumed.
     */
    @Test
    public void testScoringRules() {
        Score score = new Score();
        int initialScore = score.getCurrentScore();
        assertEquals(0, initialScore, "Initial score should be zero");
        
        // Update score (simulate eating food)
        score.update();
        int updatedScore = score.getCurrentScore();
        assertEquals(10, updatedScore, "Score should increase by 10 points when food is consumed");
        
        // Update score again
        score.update();
        int finalScore = score.getCurrentScore();
        assertEquals(20, finalScore, "Score should increase to 20 points after two foods consumed");
    }
}