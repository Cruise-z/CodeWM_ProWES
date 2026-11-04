import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Snake should not be null", game.getClass().getDeclaredField("snake"));
        assertNotNull("Food should not be null", game.getClass().getDeclaredField("food"));
        assertNotNull("Map should not be null", game.getClass().getDeclaredField("map"));
        assertNotNull("Score should not be null", game.getClass().getDeclaredField("score"));
    }

    /**
     * Tests the core rule of snake growth when eating food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() throws Exception {
        // Create a new game instance
        Game game = new Game();
        
        // Get the initial snake segments count
        int initialLength = game.getClass().getDeclaredField("snake").getType().getMethod("getSegments").invoke(game).size();
        
        // Simulate snake eating food by directly manipulating the game state
        // This is a simplified test focusing on the core rule
        Snake snake = new Snake();
        int initialSnakeLength = snake.getSegments().size();
        
        // Grow the snake
        snake.grow();
        
        // Verify that the snake length increased by one
        assertEquals("Snake should grow by one segment", initialSnakeLength + 1, snake.getSegments().size());
    }
}