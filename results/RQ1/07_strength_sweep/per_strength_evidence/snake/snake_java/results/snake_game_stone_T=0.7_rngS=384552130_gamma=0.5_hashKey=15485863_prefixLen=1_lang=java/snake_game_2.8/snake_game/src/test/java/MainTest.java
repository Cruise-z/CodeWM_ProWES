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
    public void testMainRuntimeWiring() {
        // Simply verify that we can create and run the main class
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize food position
        food.generate(map);
        
        // Store initial snake length
        int initialLength = snake.getBody().length;
        
        // Simulate snake eating food by making head position match food position
        int[] foodPosition = food.getPosition();
        snake.setDirection(Direction.RIGHT);
        
        // Move snake towards food position
        // We'll directly modify snake head position for testing purposes
        int[][] body = snake.getBody();
        body[0][0] = foodPosition[0];
        body[0][1] = foodPosition[1];
        
        // Verify snake has grown
        assertTrue(snake.getBody().length > initialLength, 
                  "Snake should grow when it eats food");
    }
}