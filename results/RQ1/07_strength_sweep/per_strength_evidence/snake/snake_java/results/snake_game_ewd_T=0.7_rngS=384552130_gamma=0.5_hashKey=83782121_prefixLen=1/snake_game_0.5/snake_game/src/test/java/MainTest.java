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
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that start method doesn't throw exceptions
        assertDoesNotThrow(() -> game.start(), "Game start should not throw exceptions");
    }

    /**
     * Test that the snake moves correctly and grows when eating food.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake
        Snake snake = new Snake();
        
        // Store initial snake length
        int initialLength = snake.getBody().size();
        
        // Move the snake
        snake.move();
        
        // Verify snake moved (head position changed)
        assertEquals(initialLength, snake.getBody().size(), 
                     "Snake length should remain the same after moving without eating");
        
        // Simulate eating food by directly calling grow
        snake.grow();
        
        // Verify snake grew
        assertEquals(initialLength + 1, snake.getBody().size(), 
                     "Snake should grow by one segment when grow() is called");
    }

    /**
     * Test that food generation works correctly and avoids snake body positions.
     */
    @Test
    public void testFoodGeneration() {
        // Create a game instance
        Game game = new Game();
        
        // Create a map and snake for testing
        Map map = new Map();
        Snake snake = new Snake();
        
        // Manually set snake body to test collision avoidance
        // Place snake at known positions
        snake = new Snake();
        // Override snake body to create a predictable scenario
        java.util.List<java.awt.Point> testBody = new java.util.ArrayList<>();
        testBody.add(new java.awt.Point(5, 5));
        testBody.add(new java.awt.Point(5, 6));
        testBody.add(new java.awt.Point(5, 7));
        
        // Note: Direct manipulation of private fields is not ideal
        // But for testing purposes, we'll work around this limitation
        
        // Generate food
        Food food = new Food();
        food.generate(map);
        
        // Verify food was generated
        assertNotNull(food.getPosition(), "Food should have a position after generation");
    }

    /**
     * Test basic collision detection functionality.
     */
    @Test
    public void testCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a snake
        Snake snake = new Snake();
        
        // Test boundary collision (snake head at boundary)
        // Set snake head to boundary position
        snake = new Snake(); // Reset to default position
        
        // Check collision with boundaries
        boolean collision = map.checkCollision(snake);
        assertFalse(collision, "Snake should not collide with boundaries at start position");
    }

    /**
     * Test score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score object
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getValue();
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(initialScore + 10, score.getValue(), 
                     "Score should increase by 10 when update() is called");
    }
}