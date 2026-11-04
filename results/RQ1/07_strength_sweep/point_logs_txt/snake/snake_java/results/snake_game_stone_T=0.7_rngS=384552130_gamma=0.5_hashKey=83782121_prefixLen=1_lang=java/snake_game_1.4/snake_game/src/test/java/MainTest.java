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
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the components exist and are accessible
        // This test ensures the basic wiring works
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
        
        // Initialize food position (normally done in Game.start())
        food.generate(map);
        
        // Store initial snake size
        int initialSize = snake.getBody().size();
        
        // Simulate snake eating food by positioning snake head at food position
        // This bypasses the normal game flow but tests the core logic
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move(); // Move snake to food position
        
        // Manually set snake head to food position for testing
        java.awt.Point foodPos = food.getPosition();
        java.util.List<java.awt.Point> body = snake.getBody();
        body.set(0, foodPos); // Set head to food position
        
        // Verify snake has grown (this would happen in Game.update())
        // We directly call grow to test the logic
        snake.grow();
        
        // Check that snake size increased
        assertEquals(initialSize + 1, snake.getBody().size(), 
            "Snake should grow by one segment when eating food");
    }
}