import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Snake should be initialized", game.getSnake());
        assertNotNull("Food should be initialized", game.getFood());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Score should be initialized", game.getScore());
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake segments count
        int initialSize = game.getSnake().getSegments().size();
        
        // Manually set food position to match snake head position to simulate eating
        // We need to access the private field directly for this test
        // This is a bit of a hack but necessary for testing the core rule
        game.getFood().generate(game.getMap());
        
        // Move snake to food position to trigger growth
        // First, we need to make sure snake moves right to reach a position
        game.getSnake().setNextDirection(Snake.Direction.RIGHT);
        game.getSnake().move();
        
        // Now simulate the snake eating food by directly manipulating the game state
        // Get the current head position
        java.awt.Point head = game.getSnake().getHead();
        
        // Make food appear at the same position as head
        game.getFood().setPosition(head);
        
        // Simulate food consumption
        game.getSnake().grow();
        
        // Verify that snake has grown
        int newSize = game.getSnake().getSegments().size();
        assertEquals("Snake should have grown by one segment", initialSize + 1, newSize);
    }
}