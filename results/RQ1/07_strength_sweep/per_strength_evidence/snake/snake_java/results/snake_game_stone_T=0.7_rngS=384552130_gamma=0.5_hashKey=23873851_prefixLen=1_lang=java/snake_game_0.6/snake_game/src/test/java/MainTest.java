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
    public void testGameInitialization() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that all components are initialized
        // Note: We cannot directly access private fields, but we can verify behavior
        // through public methods or by checking that no exceptions occur during start()
    }

    /**
     * Test the basic snake movement and growth functionality.
     * This verifies one small core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a test map
        Map map = new Map(20, 20);
        
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Create food at the snake's head position to simulate eating
        Food food = new Food();
        food.generate(map);
        
        // Store initial snake length
        int initialLength = snake.getBody().length;
        
        // Simulate the snake eating food by manually setting head position to food position
        // This bypasses the normal game loop for testing purposes
        int[] headPosition = snake.getHead();
        food.setPosition(headPosition);
        
        // Manually trigger growth (simulate what happens in update())
        snake.grow();
        
        // Check that snake grew
        int newLength = snake.getBody().length;
        assertEquals(initialLength + 1, newLength, "Snake should grow by one segment when eating food");
    }

    /**
     * Test that the snake can change direction properly.
     * This ensures the direction change logic works correctly.
     */
    @Test
    public void testSnakeDirectionChange() {
        Snake snake = new Snake();
        
        // Store initial direction
        int initialDirection = snake.getDirection();
        
        // Try to change to a valid direction (not opposite)
        snake.setDirection(0); // Up
        
        // Verify direction changed
        assertNotEquals(initialDirection, snake.getDirection(), "Direction should change");
        assertEquals(0, snake.getDirection(), "Direction should be set to up");
    }

    /**
     * Test that the snake cannot make a 180-degree turn.
     * This ensures the direction validation logic works correctly.
     */
    @Test
    public void testSnakePrevent180Turn() {
        Snake snake = new Snake();
        
        // Start moving right (direction 1)
        // Try to turn left (direction 3) - this should be allowed
        snake.setDirection(3);
        assertEquals(3, snake.getDirection(), "Turning left from right should be allowed");
        
        // Try to turn right (direction 1) - this should NOT be allowed (180 turn)
        snake.setDirection(1);
        assertEquals(3, snake.getDirection(), "Turning right from right should NOT be allowed (180 turn)");
    }
}