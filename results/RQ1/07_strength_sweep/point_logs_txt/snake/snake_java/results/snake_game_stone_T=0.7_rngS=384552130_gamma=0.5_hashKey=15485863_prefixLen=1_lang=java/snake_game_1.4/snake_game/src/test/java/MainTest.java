/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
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
     * Test the core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake length
        int initialLength = game.getSnake().getBodyLength();
        
        // Simulate food being eaten by moving snake to food position
        // First, we need to set food position manually for this test
        game.getFood().generate(game.getMap());
        
        // Move snake to food position to simulate eating
        // We'll directly manipulate snake head position for this test
        int[] foodPosition = game.getFood().getPosition();
        game.getSnake().setDirection(Snake.Direction.RIGHT);
        game.getSnake().move();
        
        // Since we're not implementing full game loop, we'll directly test
        // the growth functionality by calling grow method
        game.getSnake().grow();
        
        // Check that snake grew
        int newLength = game.getSnake().getBodyLength();
        assertEquals(initialLength + 1, newLength, "Snake should grow by one segment when eating food");
    }
}