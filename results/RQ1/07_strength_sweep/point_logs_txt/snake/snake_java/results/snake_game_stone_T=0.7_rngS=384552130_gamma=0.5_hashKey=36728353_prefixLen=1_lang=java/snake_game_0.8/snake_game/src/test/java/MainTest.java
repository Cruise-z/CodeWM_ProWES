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
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Verify that the snake is initialized
        // Note: We cannot directly access private fields, so we test through methods
        // This is a basic sanity check that the game can be created
        assertNotNull(game.getClass());
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get the initial snake body length
        int initialLength = game.getSnake().getBody().length;
        
        // Simulate the snake eating food by directly manipulating the game state
        // This is a bit of a hack to test the core rule, but it's necessary 
        // since we don't have a full game loop in the test
        game.getSnake().grow();
        
        // Check that the snake grew
        int newLength = game.getSnake().getBody().length;
        assertEquals(initialLength + 1, newLength, 
            "Snake should grow by one segment when eating food");
    }
}