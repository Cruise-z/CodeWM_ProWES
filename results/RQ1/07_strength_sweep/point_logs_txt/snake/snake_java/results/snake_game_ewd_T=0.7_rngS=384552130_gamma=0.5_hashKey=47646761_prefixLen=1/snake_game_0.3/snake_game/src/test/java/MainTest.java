/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that game can be started (no exceptions thrown)
        assertDoesNotThrow(() -> game.start(), "Game start should not throw exceptions");
    }

    /**
     * Test the basic snake movement functionality.
     * This verifies one small core rule: snake moves in the correct direction.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake at origin
        Snake snake = new Snake();
        
        // Verify initial position
        assertEquals(new java.awt.Point(10, 10), snake.getHead(), "Snake should start at initial position");
        
        // Move snake right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Verify new position after moving right
        assertEquals(new java.awt.Point(11, 10), snake.getHead(), "Snake should move right");
        
        // Move snake down
        snake.setDirection(Snake.Direction.DOWN);
        snake.move();
        
        // Verify new position after moving down
        assertEquals(new java.awt.Point(11, 11), snake.getHead(), "Snake should move down");
    }

    /**
     * Test that the snake grows when food is consumed.
     */
    @Test
    public void testSnakeGrowth() {
        Snake snake = new Snake();
        int initialLength = snake.getBody().size();
        
        // Grow the snake
        snake.grow();
        
        // Verify length increased
        assertEquals(initialLength + 1, snake.getBody().size(), "Snake should grow by one segment");
    }

    /**
     * Test that food generation finds a valid position.
     */
    @Test
    public void testFoodGeneration() {
        // Create a simple map
        Map map = new Map(20, 20);
        
        // Create food
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Verify food has a position
        assertNotNull(food.getPosition(), "Food should have a position after generation");
    }

    /**
     * Test score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        Score score = new Score();
        int initialScore = score.getValue();
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(initialScore + 10, score.getValue(), "Score should increase by 10");
    }
}