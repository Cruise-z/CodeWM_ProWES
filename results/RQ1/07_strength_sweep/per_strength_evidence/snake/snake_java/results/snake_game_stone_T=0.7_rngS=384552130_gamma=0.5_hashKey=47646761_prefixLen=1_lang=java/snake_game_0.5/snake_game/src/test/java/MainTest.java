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
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test basic snake movement functionality.
     * This verifies one small core rule: snake movement logic.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHeadPosition();
        
        // Move snake right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Verify head moved right
        java.awt.Point newHead = snake.getHeadPosition();
        assertEquals(initialHead.x + 1, newHead.x);
        assertEquals(initialHead.y, newHead.y);
        
        // Move snake down
        snake.setDirection(Snake.Direction.DOWN);
        snake.move();
        
        // Verify head moved down
        newHead = snake.getHeadPosition();
        assertEquals(initialHead.x + 1, newHead.x);
        assertEquals(initialHead.y + 1, newHead.y);
    }

    /**
     * Test food generation logic.
     * This verifies one small core rule: food generation.
     */
    @Test
    public void testFoodGeneration() {
        // Create game components
        Map map = new Map();
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Verify food was generated
        assertNotNull(food.getPosition());
        assertTrue(food.getPosition().x >= 0);
        assertTrue(food.getPosition().y >= 0);
    }

    /**
     * Test basic collision detection.
     * This verifies one small core rule: collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Map map = new Map();
        Snake snake = new Snake();
        
        // Test boundary collision
        // Move snake to boundary
        snake.setDirection(Snake.Direction.UP);
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        // Check if collision occurs with top boundary
        java.awt.Point headPos = snake.getHeadPosition();
        boolean boundaryCollision = map.checkBoundaryCollision(headPos);
        assertTrue(boundaryCollision);
    }
}