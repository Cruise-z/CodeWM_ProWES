/**
 * Protocol-level test for the Snake game.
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
        // Verify that Game can be instantiated without exceptions
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that all components are properly initialized
        assertNotNull(game.getSnake(), "Snake should be initialized");
        assertNotNull(game.getFood(), "Food should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getScore(), "Score should be initialized");
    }

    /**
     * Test one small core rule: Snake movement and collision detection.
     * This test verifies that the snake can move and detect collisions correctly.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a simple map for testing
        Map map = new Map(10, 10);
        
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Verify initial snake position
        Point initialHead = snake.getHead();
        assertNotNull(initialHead, "Snake head should not be null");
        
        // Move the snake and verify it changes position
        Point originalHead = new Point(initialHead);
        snake.move();
        Point newHead = snake.getHead();
        assertNotNull(newHead, "Snake head should not be null after moving");
        assertNotEquals(originalHead, newHead, "Snake should have moved");
        
        // Test collision detection with boundaries
        // Move snake outside of map boundaries
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 15; i++) {  // Move left enough to go out of bounds
            snake.move();
        }
        
        // Check that collision is detected
        assertTrue(map.checkCollision(snake), "Snake should collide with boundary");
    }

    /**
     * Test food generation and consumption.
     * Verifies that food can be generated at valid positions.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create a map and snake for testing
        Map map = new Map(10, 10);
        Snake snake = new Snake();
        Food food = new Food();
        
        // Generate food and verify it gets a valid position
        food.generate(map);
        Point foodPosition = food.getPosition();
        assertNotNull(foodPosition, "Food position should not be null after generation");
        
        // Verify food position is valid (within map boundaries)
        assertTrue(map.isValidPosition(foodPosition.x, foodPosition.y),
                "Generated food position should be valid");
        
        // Verify food is not at snake's initial position
        assertFalse(map.isInitialSnakePosition(foodPosition.x, foodPosition.y),
                "Food should not be generated at snake's initial position");
    }

    /**
     * Test score update functionality.
     * Ensures that score increases correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        Score score = new Score();
        int initialScore = score.getCurrentScore();
        
        // Update score multiple times
        score.update();
        score.update();
        score.update();
        
        // Verify score increased correctly
        assertEquals(initialScore + 30, score.getCurrentScore(),
                "Score should increase by 30 points (3 foods * 10 points each)");
    }
}