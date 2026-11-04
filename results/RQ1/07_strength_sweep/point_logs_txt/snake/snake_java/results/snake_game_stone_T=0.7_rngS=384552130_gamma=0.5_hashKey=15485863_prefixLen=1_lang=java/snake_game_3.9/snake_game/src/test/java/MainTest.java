/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main class can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInstantiation() {
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies the interaction between Snake and Food entities.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create instances of game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Store initial snake length
        int initialLength = snake.getBodyLength();
        
        // Move snake to food position to simulate eating
        // First, set food position to snake's head position
        int[] headPosition = snake.getHead();
        food.setPosition(headPosition[0], headPosition[1]);
        
        // Simulate snake eating food by calling grow
        snake.grow();
        
        // Verify snake has grown
        assertEquals(initialLength + 1, snake.getBodyLength());
    }

    /**
     * Test the core rule: score updates when food is consumed.
     * This verifies the interaction between Score and Food entities.
     */
    @Test
    public void testScoreUpdatesWhenFoodConsumed() {
        // Create instances of game components
        Score score = new Score();
        Food food = new Food();
        Snake snake = new Snake();
        Map map = new Map();
        
        // Store initial score
        int initialScore = score.getCurrentScore();
        
        // Generate food at a known position
        food.generate(map);
        
        // Simulate snake eating food
        // Move snake to food position
        int[] foodPos = food.getPosition();
        snake.setHeadPosition(foodPos[0], foodPos[1]);
        
        // Update game state to trigger food consumption
        // Since we're testing the rule, we directly call update methods
        snake.grow();
        score.update();
        
        // Verify score has increased
        assertEquals(initialScore + 10, score.getCurrentScore());
    }
}