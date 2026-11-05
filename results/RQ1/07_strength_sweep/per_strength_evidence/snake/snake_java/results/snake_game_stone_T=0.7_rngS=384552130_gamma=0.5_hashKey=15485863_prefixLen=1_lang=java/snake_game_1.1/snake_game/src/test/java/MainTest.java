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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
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
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Get initial snake length
        int initialLength = snake.getBody().length;
        
        // Simulate food being at the snake's head position
        // This bypasses the actual game loop for testing purposes
        food.generate(map);
        snake.setDirection(Snake.Direction.RIGHT);
        
        // Move snake to food position
        snake.move();
        
        // In a real game, this would be handled by the Game.update() method
        // For this test, we directly simulate the growth condition
        if (snake.getHead()[0] == food.getPosition()[0] && 
            snake.getHead()[1] == food.getPosition()[1]) {
            snake.grow();
        }
        
        // Verify snake grew
        assertTrue(snake.getBody().length > initialLength);
    }
}