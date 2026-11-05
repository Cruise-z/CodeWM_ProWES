/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
package test.java;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import java.util.List;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Test class for the Snake game protocol compliance.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and started.
     */
    @org.junit.jupiter.api.Test
    public void testGameInitialization() {
        // Ensure game can be instantiated without exceptions
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
    }

    /**
     * Tests one small core rule: snake movement and collision detection.
     */
    @org.junit.jupiter.api.Test
    public void testSnakeMovementAndCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake from the game
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(1, snake.getSegments().size(), "Snake should start with one segment");
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Snake should start moving right");
        
        // Move the snake once
        snake.move();
        
        // Verify movement
        List<Point> segments = snake.getSegments();
        assertEquals(1, segments.size(), "Snake size should remain the same after moving");
        
        Point head = segments.get(0);
        assertEquals(11, head.x, "Head should move right by 1");
        assertEquals(10, head.y, "Head y-coordinate should remain the same");
        
        // Test collision detection with boundaries
        Map map = new Map();
        
        // Set snake to head at boundary (should collide)
        snake = new Snake();
        snake.setDirection(Snake.Direction.LEFT); // Move left to hit boundary
        
        // Manually set head to boundary position
        snake.getSegments().clear();
        snake.getSegments().add(new Point(-1, 10)); // Left boundary collision
        
        assertTrue(map.checkCollision(snake), "Snake should collide with left boundary");
        
        // Test collision with self
        snake = new Snake();
        // Create a snake that will collide with itself
        snake.getSegments().clear();
        snake.getSegments().add(new Point(10, 10)); // Head
        snake.getSegments().add(new Point(11, 10)); // Body
        snake.getSegments().add(new Point(12, 10)); // Body
        snake.getSegments().add(new Point(11, 10)); // Self collision point
        
        assertTrue(snake.collidesWithSelf(), "Snake should detect self collision");
    }
    
    /**
     * Tests food generation and consumption.
     */
    @org.junit.jupiter.api.Test
    public void testFoodGenerationAndConsumption() {
        // Create a game instance
        Game game = new Game();
        
        // Get food from the game
        Food food = new Food();
        Map map = new Map();
        
        // Generate food
        food.generate(map);
        
        // Verify food was generated
        assertNotNull(food.getPosition(), "Food should have a position after generation");
        
        // Test consumption
        food.consume();
        assertNull(food.getPosition(), "Food position should be null after consumption");
    }
    
    /**
     * Tests scoring functionality.
     */
    @org.junit.jupiter.api.Test
    public void testScoring() {
        // Create a score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getValue(), "Initial score should be zero");
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getValue(), "Score should increase by 10");
        
        // Update again
        score.update();
        
        // Verify score increased again
        assertEquals(20, score.getValue(), "Score should increase by another 10");
    }
}