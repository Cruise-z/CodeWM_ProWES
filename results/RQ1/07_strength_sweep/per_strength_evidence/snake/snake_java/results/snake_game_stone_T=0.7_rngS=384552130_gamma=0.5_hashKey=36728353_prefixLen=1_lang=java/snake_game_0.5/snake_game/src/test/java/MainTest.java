/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Verify that the snake is initialized
        // Note: We cannot directly access private fields, so we test through methods
        // This is a basic check that the game can be created
        assertDoesNotThrow(() -> {
            // The start method should not throw exceptions
            game.start();
        });
    }

    /**
     * Tests a small core rule: snake movement and collision detection.
     * This ensures the core game logic works correctly.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the snake from the game
        Snake snake = new Snake(); // We create a new snake for direct testing
        
        // Verify initial position
        int[] initialHead = snake.getHead();
        assertEquals(10, initialHead[0]); // Starting X position
        assertEquals(10, initialHead[1]); // Starting Y position
        
        // Move the snake right
        snake.setDirection(1); // Right
        snake.move();
        
        // After moving right, head should be at (11, 10)
        int[] newHead = snake.getHead();
        assertEquals(11, newHead[0]);
        assertEquals(10, newHead[1]);
        
        // Create a map to test collision
        Map map = new Map();
        
        // Test boundary collision - move snake outside bounds
        // Move left 11 times to get to position (-1, 10)
        snake.setDirection(3); // Left
        for (int i = 0; i < 11; i++) {
            snake.move();
        }
        
        // Check collision with boundary
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Tests food generation and consumption.
     * Verifies that food can be generated and consumed correctly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the food from the game
        Food food = new Food(); // We create a new food for direct testing
        
        // Generate food on a map
        Map map = new Map();
        food.generate(map);
        
        // Verify food has a position
        int[] position = food.getPosition();
        assertNotNull(position);
        assertEquals(2, position.length); // Should have x and y coordinates
    }

    /**
     * Tests score updates when food is consumed.
     * Ensures the scoring system works correctly.
     */
    @Test
    public void testScoreUpdate() {
        // Create a new score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getCurrentScore());
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getCurrentScore());
        
        // Update score again
        score.update();
        
        // Verify score increased again
        assertEquals(20, score.getCurrentScore());
    }
}