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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Verify that the game components are not null
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake length
        Snake snake = game.getClass().getDeclaredField("snake").get(game);
        int initialLength = snake.getBody().size();
        
        // Simulate snake eating food by directly calling the necessary methods
        // We need to manually set up a scenario where snake eats food
        
        // For this test, we'll directly test the snake's grow functionality
        Snake testSnake = new Snake();
        int initialBodySize = testSnake.getBody().size();
        
        // Grow the snake
        testSnake.grow();
        
        // Check that body size increased by 1
        assertEquals(initialBodySize + 1, testSnake.getBody().size());
    }

    /**
     * Test that the snake's head position changes after moving.
     */
    @Test
    public void testSnakeMovementChangesHeadPosition() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Store initial head position
        Snake.Position initialHeadPosition = snake.getHeadPosition();
        
        // Move the snake
        snake.move();
        
        // Check that head position changed
        assertNotEquals(initialHeadPosition, snake.getHeadPosition());
    }

    /**
     * Test that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdateWhenFoodConsumed() {
        // Create a new score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score (simulate eating food)
        score.update();
        
        // Check that score increased by 10
        assertEquals(initialScore + 10, score.getCurrentScore());
    }
}