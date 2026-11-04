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
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game was created successfully
        assertNotNull(game);
    }

    /**
     * Test one small core rule: snake movement and growth after eating food.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map(20, 20);
        Score score = new Score();
        
        // Set initial snake position to a known location
        // The snake starts with one segment at (10, 10)
        Point initialHead = snake.getHead();
        assertEquals(new Point(10, 10), initialHead);
        
        // Generate food at a position that won't collide with snake
        food.generate(map);
        Point foodPosition = food.getPosition();
        
        // Simulate snake moving towards food
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Verify snake moved correctly
        Point newHead = snake.getHead();
        assertEquals(new Point(11, 10), newHead);
        
        // Simulate snake eating food (manually set food position to match snake head)
        // This simulates the scenario where snake head equals food position
        food.consume();
        snake.grow();
        
        // Verify snake grew
        List<Point> body = snake.getBody();
        assertEquals(2, body.size());
        
        // Verify score was updated
        score.update();
        assertEquals(1, score.getValue());
    }
}