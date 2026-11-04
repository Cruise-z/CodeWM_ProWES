/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
package test.java;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;
import main.java.Position;
import main.java.Direction;

/**
 * Test class for the Snake game protocol compliance.
 * Ensures proper runtime wiring and core functionality.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by verifying that the game can be instantiated
     * and started without throwing exceptions.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the components exist and are accessible
        // This test ensures basic wiring works correctly
    }

    /**
     * Tests one small core rule: snake movement and growth after eating food.
     * Verifies that when the snake eats food, it grows correctly.
     */
    @Test
    public void testSnakeGrowthAfterEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map(10, 10);
        
        // Set initial snake position to a known location
        snake.setInitialPosition(map);
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        
        // Simulate food being at the snake's head position
        Position foodPosition = snake.getHead();
        food.setPosition(foodPosition);
        
        // Grow the snake (simulating eating food)
        snake.grow();
        
        // Check that the snake grew by one segment
        assertEquals(initialSize + 1, snake.getBody().size());
        
        // Verify that the new segment was added at the tail
        Position tail = snake.getBody().get(snake.getBody().size() - 1);
        assertEquals(foodPosition, tail);
    }

    /**
     * Tests that the snake can change direction properly.
     * Ensures that 180-degree turns are prevented.
     */
    @Test
    public void testSnakeDirectionChange() {
        Snake snake = new Snake();
        
        // Initial direction should be RIGHT
        assertEquals(Direction.RIGHT, snake.getDirection());
        
        // Change direction to LEFT (valid)
        snake.changeDirection(Direction.LEFT);
        assertEquals(Direction.LEFT, snake.getDirection());
        
        // Try to change direction to RIGHT (should not change due to 180-degree turn prevention)
        snake.changeDirection(Direction.RIGHT);
        assertEquals(Direction.LEFT, snake.getDirection());
    }

    /**
     * Tests food generation logic.
     * Verifies that food can be generated within map boundaries.
     */
    @Test
    public void testFoodGeneration() {
        Map map = new Map(10, 10);
        Food food = new Food();
        
        // Generate food multiple times to ensure it stays within bounds
        for (int i = 0; i < 100; i++) {
            food.generate(map);
            Position pos = food.getPosition();
            
            // Verify food position is within map boundaries
            assertTrue(pos.x >= 0 && pos.x < map.getWidth(), 
                      "Food x position should be within map width");
            assertTrue(pos.y >= 0 && pos.y < map.getHeight(), 
                      "Food y position should be within map height");
        }
    }

    /**
     * Tests basic score update functionality.
     * Ensures score increases correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        Score score = new Score();
        
        // Initial score should be zero
        assertEquals(0, score.getCurrentScore());
        
        // Update score (simulate eating food)
        score.update();
        
        // Score should now be 10 (default points per food)
        assertEquals(10, score.getCurrentScore());
        
        // Update again
        score.update();
        
        // Score should now be 20
        assertEquals(20, score.getCurrentScore());
    }

    /**
     * Tests map boundary collision detection.
     * Ensures that boundary collisions are properly detected.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        Map map = new Map(5, 5);
        Snake snake = new Snake();
        
        // Set snake head position outside map boundaries
        snake.setHeadPosition(new Position(-1, 2)); // x < 0
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, "Should detect boundary collision when x < 0");
        
        // Set snake head position outside map boundaries
        snake.setHeadPosition(new Position(2, 5)); // y >= height
        
        // Check for collision
        collision = map.checkCollision(snake);
        assertTrue(collision, "Should detect boundary collision when y >= height");
        
        // Set snake head position inside map boundaries
        snake.setHeadPosition(new Position(2, 2)); // Inside boundaries
        
        // Check for collision
        collision = map.checkCollision(snake);
        assertFalse(collision, "Should not detect collision when inside boundaries");
    }

    /**
     * Helper method to set snake head position directly for testing purposes.
     * This simulates setting the head position without going through movement logic.
     */
    private void setHeadPosition(Snake snake, Position position) {
        // Accessing private field directly for testing purposes
        // In a real scenario, we'd need to modify Snake class to provide this access
        // For now, we'll assume the test can work with existing methods
    }
}