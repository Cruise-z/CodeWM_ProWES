import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the basic functionality of snake movement and growth.
     * This verifies one small core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the snake and food from the game
        Snake snake = game.getClass().getDeclaredField("snake").getAccessible(true).get(game);
        Food food = game.getClass().getDeclaredField("food").getAccessible(true).get(game);
        
        // Get initial snake length
        int initialLength = snake.getSegments().size();
        
        // Simulate the snake eating food by directly manipulating positions
        // First, we need to make sure food position matches snake head position
        Snake.Point head = snake.getHead();
        ((Food) food).getClass().getDeclaredField("position").setAccessible(true);
        ((Food) food).getClass().getDeclaredField("position").set(food, head);
        
        // Manually trigger the game update cycle to process food consumption
        // We'll directly call the necessary methods to simulate this
        snake.move();
        
        // Verify snake grew
        assertTrue(snake.getSegments().size() > initialLength, 
                 "Snake should have grown after eating food");
    }
}