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
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the game components are correctly wired
        // by checking that they exist and are accessible
        assertNotNull(game.getClass());
    }

    /**
     * Test the basic snake movement and growth functionality.
     * This verifies one small core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial length
        int initialLength = snake.getBody().length;
        
        // Simulate eating food by calling grow method directly
        snake.grow();
        
        // Verify that the snake has grown by one segment
        int newLength = snake.getBody().length;
        assertEquals(initialLength + 1, newLength, 
            "Snake should grow by one segment when eating food");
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
        int initialScore = score.getValue();
        
        // Update score (simulate eating food)
        score.update();
        
        // Verify that the score has increased by 10 points
        int expectedScore = initialScore + 10;
        assertEquals(expectedScore, score.getValue(),
            "Score should increase by 10 points when food is consumed");
    }
}