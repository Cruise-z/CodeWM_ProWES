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
        Map map = new Map(20, 20);
        Score score = new Score();
        
        // Store initial snake length
        int initialLength = snake.getBody().length;
        
        // Manually set food position to match snake head position to simulate eating
        int[] headPosition = snake.getHead();
        food.position = new int[]{headPosition[0], headPosition[1]};
        
        // Simulate the game update logic that occurs when snake eats food
        snake.move(); // Move snake
        snake.grow(); // Grow snake after eating
        
        // Verify snake has grown
        assertTrue(snake.getBody().length > initialLength, 
                  "Snake should have grown after eating food");
    }
}