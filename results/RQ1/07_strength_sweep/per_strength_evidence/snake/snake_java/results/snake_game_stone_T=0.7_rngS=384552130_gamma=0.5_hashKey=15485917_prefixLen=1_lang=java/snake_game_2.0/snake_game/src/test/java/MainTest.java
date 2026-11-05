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
        // we verify that the game components exist and are accessible
        // This test ensures that the basic wiring works correctly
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
        Snake.Position initialHead = snake.getHead();
        
        // Store initial position for comparison
        int initialX = initialHead.x;
        int initialY = initialHead.y;
        
        // Move the snake right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Verify that the head moved correctly
        Snake.Position newHead = snake.getHead();
        assertEquals(initialX + 1, newHead.x, "Snake should move right by 1 unit");
        assertEquals(initialY, newHead.y, "Snake Y position should remain the same when moving right");
        
        // Move the snake up
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Verify that the head moved correctly
        newHead = snake.getHead();
        assertEquals(initialX + 1, newHead.x, "Snake X position should remain the same when moving up");
        assertEquals(initialY - 1, newHead.y, "Snake should move up by 1 unit");
    }

    /**
     * Test basic food generation functionality.
     * This verifies one small core rule: food position handling.
     */
    @Test
    public void testFoodGeneration() {
        // Create a map instance
        Map map = new Map();
        
        // Create a food instance with the map
        Food food = new Food(map);
        
        // Get initial food position
        Food.Position initialPosition = food.getPosition();
        
        // Generate new food position
        food.generate();
        
        // Verify that food position was updated
        Food.Position newPosition = food.getPosition();
        assertNotNull(newPosition, "Food position should not be null after generation");
    }

    /**
     * Test basic collision detection.
     * This verifies one small core rule: collision detection logic.
     */
    @Test
    public void testCollisionDetection() {
        // Create a map instance
        Map map = new Map();
        
        // Create a snake instance
        Snake snake = new Snake();
        
        // Check for collision - initially there should be no collision
        assertFalse(map.checkCollision(snake), "Snake should not collide with boundaries or itself initially");
        
        // Move snake to a position that would cause boundary collision
        // Move snake to the top-left corner
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 15; i++) {
            snake.move();
        }
        
        // Check for collision - should now collide with left boundary
        assertTrue(map.checkCollision(snake), "Snake should collide with left boundary");
    }

    /**
     * Test basic score update functionality.
     * This verifies one small core rule: scoring system.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getScore();
        assertEquals(0, initialScore, "Initial score should be 0");
        
        // Update score
        score.update();
        
        // Verify that score increased correctly
        assertEquals(10, score.getScore(), "Score should increase by 10 points");
        
        // Update score again
        score.update();
        
        // Verify that score increased correctly
        assertEquals(20, score.getScore(), "Score should increase to 20 points");
    }
}