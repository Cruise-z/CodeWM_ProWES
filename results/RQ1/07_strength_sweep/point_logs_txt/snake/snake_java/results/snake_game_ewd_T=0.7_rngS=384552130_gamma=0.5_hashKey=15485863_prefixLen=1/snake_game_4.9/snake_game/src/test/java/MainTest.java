/**
 * Protocol-level test for the Snake Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main method can be called without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainMethodRuns() {
        // Just verify that main method doesn't throw exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize food at snake's head position to simulate eating
        int[] headPosition = snake.getHead();
        food.position = headPosition.clone();
        
        // Store original length
        int originalLength = snake.getLength();
        
        // Simulate snake eating food
        snake.move();
        if (snake.getHead()[0] == food.getPosition()[0] && 
            snake.getHead()[1] == food.getPosition()[1]) {
            snake.grow();
        }
        
        // Verify snake grew
        assertEquals(originalLength + 1, snake.getLength());
    }
}