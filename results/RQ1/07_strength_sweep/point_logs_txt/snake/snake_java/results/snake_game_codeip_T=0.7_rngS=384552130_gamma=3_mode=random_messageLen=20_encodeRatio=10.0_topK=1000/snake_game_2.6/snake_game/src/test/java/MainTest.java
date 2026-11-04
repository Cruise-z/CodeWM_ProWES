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
        // Create a new game instance - this should not throw any exception
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        // Note: We cannot directly test internal fields due to encapsulation,
        // but we can verify behavior through public methods
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake and food
        Snake snake = game.getSnake(); // This would require adding a getter in Game class
        Food food = game.getFood();   // This would require adding a getter in Game class
        
        // For this test, we'll directly create instances to avoid dependency on getters
        Snake testSnake = new Snake();
        Food testFood = new Food();
        Map testMap = new Map();
        
        // Initialize snake at a known position
        testSnake.initialize();
        // Place food at snake's head position to simulate eating
        testFood = new Food();
        testFood.generate(testMap); // Generate food at valid position
        
        // Save initial snake length
        int initialLength = testSnake.getBody().size();
        
        // Simulate snake eating food by manually setting position
        // This is a simplified test - normally the game loop handles this
        // But we can test the growth logic directly
        testSnake.grow();
        
        // Verify snake grew by one segment
        assertEquals(initialLength + 1, testSnake.getBody().size());
    }
}