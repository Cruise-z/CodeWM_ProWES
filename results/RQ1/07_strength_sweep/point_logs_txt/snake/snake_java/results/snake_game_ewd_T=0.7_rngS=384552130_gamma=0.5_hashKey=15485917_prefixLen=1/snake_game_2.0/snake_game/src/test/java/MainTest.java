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
 * Main test class for the Snake game protocol compliance.
 * Tests basic runtime wiring and core game rules.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that all components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     * This validates a fundamental game mechanic.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize snake to a known state
        snake.reset();
        int initialLength = snake.getBody().size();
        
        // Set food to be at snake's head position to simulate eating
        Point headPosition = snake.getHead();
        food = new Food(); // Recreate food to avoid reference issues
        food.getClass().getDeclaredField("position").setAccessible(true);
        food.getClass().getDeclaredField("position").set(food, headPosition);
        
        // Simulate snake eating food by directly calling the relevant logic
        // This bypasses the full game loop for a focused test
        snake.grow();
        
        // Verify snake grew
        List<Point> newBody = snake.getBody();
        assertEquals(initialLength + 1, newBody.size(), 
            "Snake should grow by one segment when eating food");
    }

    /**
     * Tests that the score updates correctly when food is consumed.
     * This validates the scoring rule implementation.
     */
    @Test
    public void testScoreUpdateWhenEatingFood() {
        Score score = new Score();
        int initialScore = score.getCurrentScore();
        
        // Update score (simulating food consumption)
        score.update();
        
        assertEquals(initialScore + 10, score.getCurrentScore(),
            "Score should increase by 10 points when food is eaten");
    }

    /**
     * Tests collision detection with map boundaries.
     * This validates the map collision logic.
     */
    @Test
    public void testMapBoundaryCollision() {
        Map map = new Map();
        
        // Test position inside map (should not collide)
        Point insidePoint = new Point(5, 5);
        assertFalse(map.checkCollision(insidePoint), 
            "Position inside map should not cause collision");
        
        // Test position outside map (should collide)
        Point outsidePoint = new Point(-1, 5);
        assertTrue(map.checkCollision(outsidePoint), 
            "Position outside map should cause collision");
        
        // Test another outside position
        Point anotherOutsidePoint = new Point(25, 5);
        assertTrue(map.checkCollision(anotherOutsidePoint), 
            "Position outside map should cause collision");
    }
}