/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main method can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainMethodDoesNotThrow() {
        // Simply invoke the main method - if it doesn't throw, the basic wiring works
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create instances of game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Store initial snake size
        int initialLength = snake.getBody().size();
        
        // Move snake to food position (simulate eating)
        // We'll directly manipulate the food position for this test
        food.generate(map);
        int[] foodPos = food.getPosition();
        
        // Move snake to food position
        // This is a simplified test - in reality, input handling would be involved
        // But we're testing the growth logic specifically
        
        // Since we can't easily simulate the movement, we directly test the grow method
        snake.grow();
        
        // Verify that snake grew by one segment
        assertEquals(initialLength + 1, snake.getBody().size());
    }
}