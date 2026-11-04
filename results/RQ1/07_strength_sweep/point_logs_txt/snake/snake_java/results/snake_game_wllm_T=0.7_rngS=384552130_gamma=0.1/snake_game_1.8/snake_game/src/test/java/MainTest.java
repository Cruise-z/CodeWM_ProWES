import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Test that start method doesn't throw exceptions
        assertDoesNotThrow(() -> game.start(), "Game start method should not throw exceptions");
    }

    /**
     * Test basic snake movement functionality.
     * This verifies one small core rule: snake moves in the correct direction.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        int initialX = initialHead[0];
        int initialY = initialHead[1];
        
        // Move snake right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Check that head moved right
        int[] newHead = snake.getHead();
        assertEquals(initialX + 1, newHead[0], "Snake head should move right");
        assertEquals(initialY, newHead[1], "Snake head Y coordinate should remain unchanged when moving right");
        
        // Move snake up
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Check that head moved up
        newHead = snake.getHead();
        assertEquals(initialX + 1, newHead[0], "Snake head X coordinate should remain unchanged when moving up");
        assertEquals(initialY - 1, newHead[1], "Snake head should move up");
    }

    /**
     * Test that food generation works correctly.
     */
    @Test
    public void testFoodGeneration() {
        // Create game components
        Game game = new Game();
        Map map = new Map();
        
        // Generate food
        game.food.generate(map);
        
        // Check that food position is set
        int[] foodPosition = game.food.getPosition();
        assertNotNull(foodPosition, "Food position should not be null after generation");
        assertEquals(2, foodPosition.length, "Food position should have 2 elements (x,y)");
    }

    /**
     * Test basic collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a snake at the edge of the map
        Snake snake = new Snake();
        
        // Move snake to the boundary to trigger collision
        // First move it to the edge
        snake.setDirection(Snake.Direction.LEFT);
        snake.move();
        
        // Check collision with boundary
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, "Snake should collide with boundary when at edge");
    }

    /**
     * Test score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getValue();
        assertEquals(0, initialScore, "Initial score should be 0");
        
        // Update score
        score.update();
        
        // Check that score increased
        int newScore = score.getValue();
        assertEquals(10, newScore, "Score should increase by 10");
    }
}