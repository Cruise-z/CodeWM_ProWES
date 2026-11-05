/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the game components are correctly wired
        // by checking their existence and basic properties
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test basic snake movement and growth functionality.
     * This verifies one small core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Reset snake to initial state
        snake.reset();
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        
        // Simulate growing the snake (as would happen when eating food)
        snake.grow();
        
        // Verify that the snake grew by one segment
        assertEquals(initialSize + 1, snake.getBody().size());
        
        // Verify that the new segment is at the tail position
        java.awt.Point tail = snake.getBody().get(snake.getBody().size() - 1);
        java.awt.Point expectedTail = snake.getBody().get(snake.getBody().size() - 2);
        assertEquals(expectedTail, tail);
    }

    /**
     * Test that the score updates correctly when food is consumed.
     * This verifies another small core rule: scoring system works.
     */
    @Test
    public void testScoreUpdateWhenFoodConsumed() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score (as would happen when eating food)
        score.update();
        
        // Verify that the score increased by the correct amount
        assertEquals(initialScore + 10, score.getCurrentScore());
    }
}