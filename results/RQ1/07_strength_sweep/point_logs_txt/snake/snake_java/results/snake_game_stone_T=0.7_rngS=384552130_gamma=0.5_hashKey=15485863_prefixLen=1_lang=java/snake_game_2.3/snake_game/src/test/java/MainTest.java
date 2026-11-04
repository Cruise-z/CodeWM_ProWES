/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main entry point can be called without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply verify that Main.main() doesn't throw an exception
        // This is a basic runtime wiring test
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake length
        int initialLength = game.getSnake().getBodyLength();
        
        // Simulate food consumption by directly manipulating the game state
        // Normally this would happen through the game loop, but we're testing
        // the core behavior in isolation
        
        // Manually grow the snake to simulate eating food
        game.getSnake().grow();
        
        // Verify that the snake has grown
        int newLength = game.getSnake().getBodyLength();
        assertEquals(initialLength + 1, newLength, 
            "Snake should grow by one segment when it eats food");
    }
}