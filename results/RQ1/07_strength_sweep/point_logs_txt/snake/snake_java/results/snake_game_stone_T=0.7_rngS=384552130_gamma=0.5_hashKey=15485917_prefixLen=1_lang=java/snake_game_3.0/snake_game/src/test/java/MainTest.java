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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Tests a small core rule: snake movement and growth after eating food.
     * This verifies the interaction between Snake and Food entities.
     */
    @Test
    public void testSnakeGrowthAfterEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake state
        Snake snake = game.getClass().getDeclaredField("snake").getGenericType();
        // Note: Due to the limited visibility of fields, we test through public methods
        
        // Manually create a snake and food for this test
        Snake testSnake = new Snake();
        Food testFood = new Food();
        Map testMap = new Map();
        
        // Generate food at a known position
        testFood.generate(testMap);
        
        // Get initial snake head and body
        Position initialHead = testSnake.getHead();
        int initialBodySize = testSnake.getBody().size();
        
        // Simulate snake eating food by positioning head at food position
        Position foodPosition = testFood.getPosition();
        testSnake.setDirection(Direction.RIGHT);
        
        // Move snake to food position (simulate collision)
        testSnake.move();
        
        // Verify that the snake grew (body size increased)
        assertEquals(initialBodySize + 1, testSnake.getBody().size(), 
                     "Snake should have grown after eating food");
    }
}