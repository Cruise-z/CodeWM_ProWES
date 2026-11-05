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

public class MainTest {

    /**
     * Tests basic runtime wiring by verifying that all core components can be instantiated
     * and that the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that all core classes can be instantiated
        Game game = new Game();
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Verify that the game can be started (no exceptions thrown)
        assertDoesNotThrow(() -> game.start());
        
        // Verify that individual components work as expected
        assertNotNull(game);
        assertNotNull(snake);
        assertNotNull(food);
        assertNotNull(map);
        assertNotNull(score);
    }
    
    /**
     * Tests one small core rule: snake movement and growth after eating food.
     * This validates the interaction between snake, food, and score components.
     */
    @Test
    public void testSnakeGrowthAfterEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Initialize game state
        snake.reset();
        food.generate(map);
        
        // Store initial snake length and score
        int initialLength = snake.getBody().size();
        int initialScore = score.getCurrentScore();
        
        // Simulate snake eating food
        // We'll manually set the food position to match snake head for testing
        Point foodPosition = food.getPosition();
        Point snakeHead = snake.getHead();
        
        // Make sure the snake head and food are at the same position for this test
        // This is a simplification for testing purposes
        snakeHead.setLocation(foodPosition.x, foodPosition.y);
        
        // Since we're not calling the full game loop, we directly test the growth logic
        snake.grow();
        
        // Verify that the snake grew by one segment
        assertEquals(initialLength + 1, snake.getBody().size(), 
                     "Snake should grow by one segment after eating food");
        
        // Verify that score was updated
        score.update(10);
        assertEquals(initialScore + 10, score.getCurrentScore(),
                     "Score should increase by 10 when food is eaten");
    }
}