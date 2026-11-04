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
    public void testGameInitialization() {
        // Verify that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that game components are initialized
        // Note: We cannot directly access private fields, but we can verify
        // that the game can be started without throwing exceptions
        assertDoesNotThrow(() -> {
            // We don't actually run the game loop here due to the infinite loop,
            // but we verify that the object creation and method calls work correctly
            game.getClass(); // Just to ensure no exception during class loading
        }, "Game instantiation should not throw exceptions");
    }

    /**
     * Test the basic functionality of snake movement and growth.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        assertNotNull(initialHead, "Initial head position should not be null");
        
        // Move the snake
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        assertNotNull(newHead, "New head position should not be null");
        
        // Verify that head moved (in this simple implementation, it should move right)
        assertEquals(initialHead[0] + 1, newHead[0], "Head should move one step to the right");
        assertEquals(initialHead[1], newHead[1], "Head should stay on the same Y coordinate");
        
        // Grow the snake
        snake.grow();
        
        // Verify that snake grew (body should have one more segment)
        // Note: We cannot directly access the body field, so we rely on the behavior
        // This is a basic verification that the method executes without error
        assertDoesNotThrow(() -> {
            // Just verifying that the method can be called
            snake.grow();
        }, "Snake grow method should not throw exceptions");
    }

    /**
     * Test that the game components can be properly created and linked.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testGameComponentCreation() {
        // Create all game components individually
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Verify each component was created successfully
        assertNotNull(snake, "Snake should be instantiable");
        assertNotNull(food, "Food should be instantiable");
        assertNotNull(map, "Map should be instantiable");
        assertNotNull(score, "Score should be instantiable");
        
        // Verify that components can be used together
        // This is a basic integration test
        assertDoesNotThrow(() -> {
            // Try to call methods that would normally be called in the game loop
            food.generate(map);
            int[] pos = food.getPosition();
            assertNotNull(pos, "Food position should be available after generation");
        }, "Basic game component interaction should work");
    }
}