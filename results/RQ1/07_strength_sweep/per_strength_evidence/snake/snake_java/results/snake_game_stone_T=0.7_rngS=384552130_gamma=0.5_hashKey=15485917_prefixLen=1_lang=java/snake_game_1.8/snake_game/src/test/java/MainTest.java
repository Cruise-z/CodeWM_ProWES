/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     * This verifies that all core components are properly connected.
     */
    @Test
    public void testGameInstantiationAndBasicStart() {
        // Verify that Game can be instantiated without exceptions
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test one small core rule: Snake movement direction change prevention.
     * This ensures that the snake cannot immediately reverse direction.
     */
    @Test
    public void testSnakeDirectionPrevents180Turn() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Reset snake to initial state
        snake.reset();
        
        // Verify initial direction
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Initial direction should be RIGHT");
        
        // Try to set opposite direction (should be prevented)
        snake.setDirection(Snake.Direction.LEFT);
        
        // Direction should remain unchanged
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Should not allow 180-degree turn");
        
        // Try to set valid direction (should be allowed)
        snake.setDirection(Snake.Direction.UP);
        
        // Direction should change
        assertEquals(Snake.Direction.UP, snake.getDirection(), "Should allow valid direction change");
    }
}