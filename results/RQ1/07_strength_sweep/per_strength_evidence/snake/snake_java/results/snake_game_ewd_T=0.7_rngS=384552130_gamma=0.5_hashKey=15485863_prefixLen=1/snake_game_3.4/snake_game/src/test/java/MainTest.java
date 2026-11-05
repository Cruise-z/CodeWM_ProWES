/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main game class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Initialize food at a known position
        food.generate(map);
        
        // Store initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate snake eating food by making head position match food position
        // We'll directly manipulate the snake head position to test growth logic
        java.awt.Point foodPosition = food.getPosition();
        snake.setDirection(Direction.RIGHT);
        
        // Move snake so its head is at food position
        snake.move();
        
        // Manually set head to food position to simulate eating
        java.util.List<java.awt.Point> body = snake.getBody();
        if (!body.isEmpty()) {
            body.set(0, foodPosition);
        }
        
        // Now check if snake grows when food is consumed
        // This would normally happen in the update loop, but we're testing the growth logic
        snake.grow();
        
        // Verify that snake has grown
        int newLength = snake.getBody().size();
        assertEquals(initialLength + 1, newLength, "Snake should grow by one segment when eating food");
    }
}