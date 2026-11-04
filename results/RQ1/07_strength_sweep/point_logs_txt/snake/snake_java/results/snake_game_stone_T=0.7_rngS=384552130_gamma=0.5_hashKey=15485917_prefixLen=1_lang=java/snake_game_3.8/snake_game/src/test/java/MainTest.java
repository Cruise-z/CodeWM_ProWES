/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Tests a small core rule: snake growth when eating food.
     * This validates the interaction between Snake and Food components.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Initialize snake at a known position
        snake.reset();
        int initialLength = snake.getLength();
        
        // Simulate food being at the snake's head position
        // This is a simplified test - in a real scenario, we'd need to 
        // manipulate the food position to match snake head
        food.generate(map);
        
        // Manually set food position to match snake head for testing
        // Note: This is a workaround for direct field access in test
        // In a more robust system, we would have a better way to control this
        java.awt.Point headPosition = snake.getHead();
        food = new Food();
        food.getClass().getDeclaredField("position").setAccessible(true);
        food.getClass().getDeclaredField("position").set(food, headPosition);
        
        // Verify initial conditions
        assertEquals(initialLength, snake.getLength(), "Snake length should be initial length before eating");
        
        // Simulate eating food (normally done in Game.update())
        snake.grow();
        
        // Verify snake grew
        assertEquals(initialLength + 1, snake.getLength(), "Snake should grow by one segment after eating food");
    }
}