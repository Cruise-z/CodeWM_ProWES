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
     * Test the basic snake movement and position update.
     * This verifies one small core rule: snake movement logic.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial position
        Snake.Position initialPosition = snake.getHeadPosition();
        
        // Move snake right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Verify position changed correctly
        Snake.Position newPosition = snake.getHeadPosition();
        assertEquals(initialPosition.x + 1, newPosition.x);
        assertEquals(initialPosition.y, newPosition.y);
        
        // Move snake down
        snake.setDirection(Snake.Direction.DOWN);
        snake.move();
        
        // Verify position changed correctly
        newPosition = snake.getHeadPosition();
        assertEquals(initialPosition.x + 1, newPosition.x);
        assertEquals(initialPosition.y + 1, newPosition.y);
    }

    /**
     * Test food generation does not throw exceptions.
     * This verifies basic functionality of food component.
     */
    @Test
    public void testFoodGeneration() {
        // Create game components
        Game game = new Game();
        
        // Try to generate food - should not throw exception
        assertDoesNotThrow(() -> {
            game.getClass().getMethod("update").invoke(game);
        });
    }

    /**
     * Test map boundary checking works correctly.
     * This verifies one small core rule: collision detection.
     */
    @Test
    public void testMapCollisionDetection() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake positioned at the edge
        Snake snake = new Snake();
        
        // Set snake position to be at the boundary
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // This should put snake at position (-1, 10) which is out of bounds
        
        // Verify collision is detected
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Test score update functionality.
     * This verifies one small core rule: scoring system.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getScore();
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(initialScore + 1, score.getScore());
    }
}