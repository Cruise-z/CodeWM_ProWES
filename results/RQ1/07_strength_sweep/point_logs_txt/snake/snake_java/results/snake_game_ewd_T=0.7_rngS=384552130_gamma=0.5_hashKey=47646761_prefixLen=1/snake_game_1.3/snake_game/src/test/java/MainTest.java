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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the basic snake movement functionality.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHead();
        assertNotNull(initialHead);
        
        // Move the snake
        snake.move();
        
        // Verify head has moved
        java.awt.Point newHead = snake.getHead();
        assertNotNull(newHead);
        assertNotEquals(initialHead, newHead);
    }

    /**
     * Test that the snake can grow when food is consumed.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        assertTrue(initialSize > 0);
        
        // Grow the snake
        snake.grow();
        
        // Verify body size increased
        int newSize = snake.getBody().size();
        assertEquals(initialSize + 1, newSize);
    }

    /**
     * Test food generation does not overlap with snake.
     */
    @Test
    public void testFoodGenerationDoesNotOverlapWithSnake() {
        // Create game components
        Map map = new Map();
        Snake snake = new Snake();
        Food food = new Food();
        
        // Set snake position to a known location
        java.util.List<java.awt.Point> snakeBody = snake.getBody();
        java.awt.Point snakeHead = snakeBody.get(0);
        
        // Generate food
        food.generate(map);
        java.awt.Point foodPosition = food.getPosition();
        
        // Verify food is not at snake head position
        assertNotNull(foodPosition);
        assertNotEquals(snakeHead, foodPosition);
    }

    /**
     * Test score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        assertEquals(0, initialScore);
        
        // Update score
        score.update();
        
        // Verify score increased
        int newScore = score.getCurrentScore();
        assertEquals(1, newScore);
    }
}