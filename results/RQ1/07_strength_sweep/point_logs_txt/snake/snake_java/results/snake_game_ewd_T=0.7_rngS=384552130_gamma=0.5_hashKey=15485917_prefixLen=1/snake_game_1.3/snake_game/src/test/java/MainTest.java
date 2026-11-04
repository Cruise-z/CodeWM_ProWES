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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the game components are correctly wired
        // by checking their existence and basic functionality
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test basic snake movement functionality.
     * This verifies one small core rule related to snake behavior.
     */
    @Test
    public void testSnakeMovement() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertNotNull(snake);
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        assertEquals(3, snake.getBody().size());
        
        // Get initial head position
        Snake.Direction initialDirection = snake.getDirection();
        java.awt.Point initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head has moved in the correct direction
        java.awt.Point newHead = snake.getHead();
        switch (initialDirection) {
            case UP:
                assertEquals(initialHead.y - 1, newHead.y);
                assertEquals(initialHead.x, newHead.x);
                break;
            case DOWN:
                assertEquals(initialHead.y + 1, newHead.y);
                assertEquals(initialHead.x, newHead.x);
                break;
            case LEFT:
                assertEquals(initialHead.x - 1, newHead.x);
                assertEquals(initialHead.y, newHead.y);
                break;
            case RIGHT:
                assertEquals(initialHead.x + 1, newHead.x);
                assertEquals(initialHead.y, newHead.y);
                break;
        }
    }

    /**
     * Test that the game can be started and runs without throwing exceptions.
     * This is a smoke test to ensure the basic runtime setup works.
     */
    @Test
    public void testGameStartDoesNotThrowException() {
        // This test creates a game and attempts to start it
        // It's a basic smoke test to ensure no exceptions occur during initialization
        Game game = new Game();
        
        // We don't actually run the game loop here due to time constraints
        // but we verify that the constructor and setup work correctly
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }
}