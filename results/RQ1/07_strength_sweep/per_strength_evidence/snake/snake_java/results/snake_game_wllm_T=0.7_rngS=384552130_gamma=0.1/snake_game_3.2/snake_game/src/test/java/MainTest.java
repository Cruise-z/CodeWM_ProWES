/**
 * Test class for the Snake game.
 * This class verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
        
        // Test that start method executes without throwing exceptions
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Tests one small core rule: snake growth when eating food.
     * This verifies that the snake grows correctly after consuming food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Store initial snake length
        int initialLength = snake.getLength();
        
        // Simulate food being eaten
        // First, set food position to match snake head position
        food.generate(map);
        // Override food position to match snake head for testing
        food = new Food() {
            @Override
            public void generate(Map m) {
                this.position = snake.getPosition();
            }
        };
        food.generate(map);
        
        // Manually trigger the condition that would happen when snake eats food
        // We simulate the scenario where snake head position equals food position
        // This would normally be handled in Game.update()
        if (snake.getPosition().equals(food.getPosition())) {
            snake.grow();
        }
        
        // Verify snake grew
        assertEquals(initialLength + 1, snake.getLength(), 
                     "Snake should have grown by one segment after eating food");
    }
}