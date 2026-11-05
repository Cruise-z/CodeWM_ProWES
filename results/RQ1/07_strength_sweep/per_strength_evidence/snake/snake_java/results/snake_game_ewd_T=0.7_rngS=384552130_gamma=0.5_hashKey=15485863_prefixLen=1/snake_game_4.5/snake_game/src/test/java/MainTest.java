/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main game class can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Since start() method currently just calls update(), 
        // we verify it doesn't throw exceptions
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Test the core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake body size
        int initialBodySize = game.snake.getBody().size();
        
        // Manually set food position to match snake head position to simulate eating
        game.food.position = game.snake.getHead();
        
        // Update game state to trigger food consumption
        game.update();
        
        // After consuming food, snake should have grown
        int newSize = game.snake.getBody().size();
        assertEquals(initialBodySize + 1, newSize, 
            "Snake should grow by one segment when eating food");
    }

    /**
     * Test the core rule: score increases when food is consumed.
     */
    @Test
    public void testScoreIncreaseWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial score
        int initialScore = game.score.getPoints();
        
        // Manually set food position to match snake head position to simulate eating
        game.food.position = game.snake.getHead();
        
        // Update game state to trigger food consumption
        game.update();
        
        // Score should have increased by 10
        int expectedScore = initialScore + 10;
        assertEquals(expectedScore, game.score.getPoints(),
            "Score should increase by 10 when food is consumed");
    }

    /**
     * Test that the game correctly detects collisions with boundaries.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Move snake to a position that would cause boundary collision
        // We'll directly modify snake head position to test collision detection
        game.snake.head = new Snake.Position(-1, 0); // Out of bounds left
        
        // Check collision - should return true
        assertTrue(game.map.checkCollision(game.snake),
            "Should detect collision with left boundary");
    }

    /**
     * Test that the game correctly detects collisions with itself.
     */
    @Test
    public void testSelfCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a simple scenario where snake collides with itself
        // First grow the snake so it has a body
        game.snake.grow();
        
        // Now move head to the same position as the first body segment
        Snake.Position headPos = game.snake.getHead();
        Snake.Position bodyPos = game.snake.getBody().get(0);
        game.snake.head = bodyPos;
        
        // Check collision - should return true
        assertTrue(game.map.checkCollision(game.snake),
            "Should detect collision with self");
    }
}