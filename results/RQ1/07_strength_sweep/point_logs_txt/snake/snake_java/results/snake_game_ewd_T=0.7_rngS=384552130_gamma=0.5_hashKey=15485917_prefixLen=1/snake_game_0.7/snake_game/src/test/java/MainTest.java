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
        // Verify that all core components can be instantiated
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that game components are properly initialized
        Snake snake = new Snake();
        assertNotNull(snake);
        
        Food food = new Food();
        assertNotNull(food);
        
        Map map = new Map();
        assertNotNull(map);
        
        Score score = new Score();
        assertNotNull(score);
    }

    /**
     * Tests one small core rule: snake movement and growth.
     * Verifies that the snake can move and grow correctly.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake and verify initial state
        Snake snake = new Snake();
        List<Point> initialBody = snake.getBody();
        assertEquals(3, initialBody.size(), "Snake should have initial size of 3");
        
        // Verify initial head position
        Point initialHead = snake.getHead();
        assertEquals(10, initialHead.x, "Initial head x position should be 10");
        assertEquals(10, initialHead.y, "Initial head y position should be 10");
        
        // Move the snake and verify it changes position
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        Point newHead = snake.getHead();
        assertEquals(10, newHead.x, "Head x position should remain 10 after moving up");
        assertEquals(9, newHead.y, "Head y position should decrease to 9 after moving up");
        
        // Grow the snake and verify size increases
        snake.grow();
        List<Point> bodyAfterGrow = snake.getBody();
        assertEquals(4, bodyAfterGrow.size(), "Snake should have size 4 after growing");
    }

    /**
     * Tests the food generation functionality.
     * Verifies that food can be generated and its position can be retrieved.
     */
    @Test
    public void testFoodGeneration() {
        Food food = new Food();
        Map map = new Map();
        
        // Verify initial food position
        Point initialPosition = food.getPosition();
        assertEquals(5, initialPosition.x, "Initial food x position should be 5");
        assertEquals(5, initialPosition.y, "Initial food y position should be 5");
        
        // Generate new food position
        food.generate(map);
        Point newPosition = food.getPosition();
        // Note: In this simplified implementation, the position remains the same
        // but in a full implementation, this would be randomized
        assertEquals(5, newPosition.x, "Food x position should remain 5 after generation");
        assertEquals(5, newPosition.y, "Food y position should remain 5 after generation");
    }

    /**
     * Tests collision detection with map boundaries.
     * Verifies that the snake correctly detects boundary collisions.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        Map map = new Map(20, 20);
        Snake snake = new Snake();
        
        // Test normal position (should not collide)
        assertFalse(map.checkCollision(snake), "Snake should not collide at initial position");
        
        // Move snake to boundary (x=0) and test collision
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 11; i++) {
            snake.move();
        }
        assertTrue(map.checkCollision(snake), "Snake should collide when hitting left boundary");
    }

    /**
     * Tests score update functionality.
     * Verifies that the score correctly increments when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getScore(), "Initial score should be 0");
        
        // Update score multiple times
        score.update();
        assertEquals(10, score.getScore(), "Score should be 10 after one update");
        
        score.update();
        assertEquals(20, score.getScore(), "Score should be 20 after two updates");
        
        // Reset score
        score.reset();
        assertEquals(0, score.getScore(), "Score should be reset to 0");
    }
}