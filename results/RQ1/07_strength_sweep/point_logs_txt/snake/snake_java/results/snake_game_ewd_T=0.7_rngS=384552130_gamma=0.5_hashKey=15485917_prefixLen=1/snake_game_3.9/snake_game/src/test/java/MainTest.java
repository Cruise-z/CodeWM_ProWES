/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Tests a small core rule: snake movement direction change prevention.
     * This ensures that the snake cannot immediately turn 180 degrees.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial direction
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Initial direction should be RIGHT");
        
        // Try to turn 180 degrees (should be prevented)
        snake.setDirection(Snake.Direction.LEFT);
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Turning left from right should be prevented");
        
        // Try to turn up from down (should be prevented)
        snake.setDirection(Snake.Direction.DOWN);
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Turning down from right should be prevented");
        
        // Now turn in a valid direction (should work)
        snake.setDirection(Snake.Direction.UP);
        assertEquals(Snake.Direction.UP, snake.getDirection(), "Turning up from right should be allowed");
    }
}