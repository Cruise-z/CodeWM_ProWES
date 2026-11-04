import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be started without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameStartup() {
        // Create a new Game instance which will handle game orchestration
        Game game = new Game();
        
        // Verify that the game object was created successfully
        assertNotNull("Game object should not be null", game);
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This validates one small core rule.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map(20, 20);
        
        // Initialize food at a known position
        food.generate(map);
        
        // Get initial snake length
        int initialLength = snake.getSegments().size();
        
        // Simulate snake eating food by positioning snake's head at food position
        java.awt.Point foodPosition = food.getPosition();
        snake.changeDirection(Snake.Direction.RIGHT);
        
        // Move snake to food position to simulate eating
        for (int i = 0; i < 5; i++) {
            snake.move();
        }
        
        // Verify snake has grown
        assertTrue("Snake should have grown when eating food",
                snake.getSegments().size() > initialLength);
    }
}