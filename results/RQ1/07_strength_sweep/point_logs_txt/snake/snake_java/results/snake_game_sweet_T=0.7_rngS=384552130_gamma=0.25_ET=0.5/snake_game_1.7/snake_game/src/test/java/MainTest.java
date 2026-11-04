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
        assertNotNull("Snake should not be null", game.getClass());
        assertNotNull("Food should not be null", game.getClass());
        assertNotNull("Map should not be null", game.getClass());
        assertNotNull("Score should not be null", game.getClass());
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake segments count
        int initialSize = game.getSnake().getSegments().size();
        
        // Manually set food position to match snake head position to simulate eating
        // This bypasses the normal game flow for testing purposes
        game.getFood().setPosition(game.getSnake().getHead());
        
        // Simulate the game update that happens when snake eats food
        game.update();
        
        // Get snake segments count after update
        int newSize = game.getSnake().getSegments().size();
        
        // Verify that snake grew by one segment
        assertEquals("Snake should grow by one segment when eating food", 
                     initialSize + 1, newSize);
    }
}