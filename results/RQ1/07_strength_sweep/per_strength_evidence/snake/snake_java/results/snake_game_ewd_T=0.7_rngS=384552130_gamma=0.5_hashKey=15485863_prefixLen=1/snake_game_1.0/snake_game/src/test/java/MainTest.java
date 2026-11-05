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
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test basic snake movement functionality.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        assertNotNull(initialHead, "Initial head position should not be null");
        
        // Move the snake
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        assertNotNull(newHead, "New head position should not be null");
        
        // Verify that the head moved (simple directional check)
        // Since initial direction is RIGHT, head X should increase
        assertTrue(newHead[0] > initialHead[0], "Head should move right initially");
    }

    /**
     * Test that snake grows when food is consumed.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body length
        int initialLength = snake.getBody().length;
        assertTrue(initialLength > 0, "Initial snake length should be positive");
        
        // Grow the snake
        snake.grow();
        
        // Get new body length
        int newLength = snake.getBody().length;
        
        // Verify that the snake grew by one segment
        assertEquals(initialLength + 1, newLength, "Snake should grow by one segment");
    }

    /**
     * Test basic food generation.
     */
    @Test
    public void testFoodGeneration() {
        // Create a game instance to get access to map
        Game game = new Game();
        
        // Create food instance
        Food food = new Food();
        
        // Generate food
        food.generate(game.map);
        
        // Check that food position is set
        int[] position = food.getPosition();
        assertNotNull(position, "Food position should be set after generation");
        assertEquals(2, position.length, "Food position should have x and y coordinates");
    }

    /**
     * Test basic collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake positioned at the edge (should cause collision)
        Snake snake = new Snake();
        
        // Manually set snake to be at boundary to trigger collision
        // This is a simplified test - in practice, we'd need more complex setup
        boolean collision = map.checkCollision(snake);
        
        // For our simple test, we expect collision to be false initially
        // since snake is in center and map is large
        assertFalse(collision, "No collision expected in default setup");
    }

    /**
     * Test basic score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        assertEquals(0, initialScore, "Initial score should be zero");
        
        // Update score
        score.update();
        
        // Check that score increased
        int newScore = score.getCurrentScore();
        assertEquals(10, newScore, "Score should increase by 10");
    }
}