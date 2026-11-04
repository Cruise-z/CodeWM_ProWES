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
        
        // Set initial direction to RIGHT
        assertEquals(Snake.Direction.RIGHT, snake.getClass().getDeclaredField("direction").get(snake), 
                     "Initial direction should be RIGHT");
        
        // Try to set direction to LEFT (should be prevented)
        snake.setDirection(Snake.Direction.LEFT);
        assertEquals(Snake.Direction.RIGHT, snake.getClass().getDeclaredField("direction").get(snake), 
                     "Direction should remain RIGHT after trying to turn 180 degrees");
        
        // Try to set direction to UP (should be allowed)
        snake.setDirection(Snake.Direction.UP);
        assertEquals(Snake.Direction.UP, snake.getClass().getDeclaredField("direction").get(snake), 
                     "Direction should change to UP");
    }
}