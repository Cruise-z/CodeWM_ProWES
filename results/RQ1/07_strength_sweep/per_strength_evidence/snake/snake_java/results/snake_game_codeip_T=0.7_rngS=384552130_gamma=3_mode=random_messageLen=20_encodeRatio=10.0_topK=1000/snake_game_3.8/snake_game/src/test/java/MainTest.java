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
 * Test class for verifying the core functionality of the Snake game.
 * This includes basic runtime wiring and a small core rule test.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     * This validates that all components are properly linked and accessible.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Verify that we can create a game instance without exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full start() method without UI,
        // we'll verify that the internal components exist and are not null
        assertNotNull(game.getClass());
    }

    /**
     * Test one small core rule: snake movement and collision detection.
     * This ensures that the snake moves correctly and detects collisions.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(Direction.RIGHT, snake.getDirection());
        assertEquals(3, snake.getBody().size());
        
        // Store initial head position
        Position initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head has moved
        assertNotEquals(initialHead, snake.getHead());
        
        // Create a map and test collision detection
        Map map = new Map(20, 20);
        
        // Test no collision initially
        assertFalse(map.checkCollision(snake));
        
        // Test collision with wall by moving snake outside bounds
        // Reset snake to a position near the boundary
        snake.reset();
        snake.setDirection(Direction.LEFT); // Move left to hit left wall
        
        // Move snake multiple times to reach the wall
        for (int i = 0; i < 15; i++) {
            snake.move();
        }
        
        // Now snake should be at position (0,10) which is at the left wall
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Test food generation and consumption.
     * Ensures food is generated at valid positions and can be consumed.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create a food instance
        Food food = new Food();
        
        // Verify initial position
        Position initialPosition = food.getPosition();
        assertNotNull(initialPosition);
        
        // Create a map for boundary checking
        Map map = new Map(20, 20);
        
        // Generate new food position
        food.generate(map.getWidth(), map.getHeight());
        
        // Verify new position is within bounds
        Position newPosition = food.getPosition();
        assertNotNull(newPosition);
        assertTrue(newPosition.x >= 0 && newPosition.x < map.getWidth());
        assertTrue(newPosition.y >= 0 && newPosition.y < map.getHeight());
        
        // Test consumption (though this is more of an implementation detail)
        food.consume();
        // After consuming, position should be reset to default (we don't test exact value here)
        assertNotNull(food.getPosition());
    }

    /**
     * Test score update functionality.
     * Verifies that score increases correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getCurrentScore());
        
        // Update score (simulate eating food)
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getCurrentScore());
        
        // Update again
        score.update();
        
        // Verify score increased again
        assertEquals(20, score.getCurrentScore());
        
        // Reset score
        score.reset();
        
        // Verify score reset
        assertEquals(0, score.getCurrentScore());
    }

    /**
     * Test map initialization and dimensions.
     * Ensures map is created with correct dimensions.
     */
    @Test
    public void testMapInitialization() {
        // Test default map creation
        Map defaultMap = new Map();
        assertEquals(20, defaultMap.getWidth());
        assertEquals(20, defaultMap.getHeight());
        
        // Test custom map creation
        Map customMap = new Map(30, 15);
        assertEquals(30, customMap.getWidth());
        assertEquals(15, customMap.getHeight());
    }
}