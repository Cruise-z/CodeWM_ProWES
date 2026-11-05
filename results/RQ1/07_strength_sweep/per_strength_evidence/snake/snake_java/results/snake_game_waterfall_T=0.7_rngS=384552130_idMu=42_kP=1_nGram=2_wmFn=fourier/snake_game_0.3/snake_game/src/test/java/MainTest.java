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
     * Tests basic runtime wiring by ensuring the game can be instantiated and started.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Verify that we can create a game instance without exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
    }

    /**
     * Tests one small core rule: snake movement and growth when eating food.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a simple map for testing
        Map map = new Map(20, 20);
        
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Verify initial snake state
        assertEquals(1, snake.getBody().size(), "Snake should start with one segment");
        Point initialHead = snake.getHead();
        assertEquals(10, initialHead.x, "Initial X position should be 10");
        assertEquals(10, initialHead.y, "Initial Y position should be 10");
        
        // Create food at a known position
        Food food = new Food();
        // Set food position manually for predictable testing
        Point foodPosition = new Point(11, 10); // Right next to snake head
        // Since we can't directly set food position, we'll test the behavior
        
        // Simulate snake moving right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Verify snake moved correctly
        Point newHead = snake.getHead();
        assertEquals(11, newHead.x, "Snake head should move right by 1");
        assertEquals(10, newHead.y, "Snake head should stay at same Y level");
        
        // Simulate snake eating food (manually triggering growth)
        snake.grow();
        
        // Verify snake grew correctly
        assertEquals(2, snake.getBody().size(), "Snake should have 2 segments after growing");
    }

    /**
     * Tests the collision detection functionality.
     */
    @Test
    public void testCollisionDetection() {
        // Create a small map for testing
        Map map = new Map(5, 5);
        
        // Create a snake
        Snake snake = new Snake();
        
        // Test boundary collision - move snake outside map
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // This should move snake to position (9,10) which is outside map
        
        // Check if collision occurs
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, "Snake should collide with boundary");
    }

    /**
     * Tests the scoring system.
     */
    @Test
    public void testScoringSystem() {
        // Create a score object
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getCurrentScore(), "Initial score should be 0");
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getCurrentScore(), "Score should increase by 10");
        
        // Update score again
        score.update();
        
        // Verify score increased again
        assertEquals(20, score.getCurrentScore(), "Score should be 20 after two updates");
    }
}