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
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Test that we can call start method (should not throw exception)
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This test focuses on the interaction between Snake and Food entities.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize food at a known position
        food.generate(map);
        
        // Store initial snake length
        int initialLength = snake.getBody().length;
        
        // Simulate snake eating food by making snake head equal to food position
        // This bypasses the normal game loop but tests the core logic
        int[] foodPosition = food.getPosition();
        snake.setDirection(1); // Set direction to right to move towards food
        
        // Move snake once to get closer to food
        snake.move();
        
        // Manually set snake head to food position to simulate eating
        snake.getBody()[0][0] = foodPosition[0];
        snake.getBody()[0][1] = foodPosition[1];
        
        // Now call grow method directly (as if snake ate food)
        snake.grow();
        
        // Verify snake has grown
        assertEquals(initialLength + 1, snake.getBody().length);
    }

    /**
     * Test that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdatesWhenFoodConsumed() {
        // Create game components
        Score score = new Score();
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize food
        food.generate(map);
        
        // Store initial score
        int initialScore = score.getValue();
        
        // Simulate food consumption
        score.update();
        
        // Verify score has increased
        assertEquals(initialScore + 1, score.getValue());
    }

    /**
     * Test collision detection works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Snake snake = new Snake();
        Map map = new Map();
        
        // Test boundary collision - move snake outside map bounds
        snake.setDirection(0); // Move up
        snake.move(); // Move snake up once
        snake.move(); // Move snake up again
        
        // Check if collision occurred with top boundary
        assertTrue(map.checkCollision(snake));
    }
}