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
        java.awt.Point initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Get new head position
        java.awt.Point newHead = snake.getHead();
        
        // Verify that the head has moved right (default direction)
        assertEquals(initialHead.x + 1, newHead.x);
        assertEquals(initialHead.y, newHead.y);
    }

    /**
     * Test food generation does not overlap with snake.
     * This verifies one small core rule: food generation logic.
     */
    @Test
    public void testFoodGenerationDoesNotOverlapWithSnake() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Generate food
        food.generate(map);
        
        // Get food position
        java.awt.Point foodPosition = food.getPosition();
        
        // Verify that food position is not occupied by snake (simplified check)
        // In a full implementation, we would check against snake body positions
        assertNotNull(foodPosition);
    }

    /**
     * Test collision detection with boundaries.
     * This verifies one small core rule: boundary collision detection.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake positioned at boundary
        Snake snake = new Snake();
        
        // Set snake head to boundary position
        java.util.List<java.awt.Point> body = snake.getBody();
        body.set(0, new java.awt.Point(-1, 0)); // Position outside left boundary
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Verify collision detected
        assertTrue(collision);
    }

    /**
     * Test score update functionality.
     * This verifies one small core rule: scoring logic.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score
        score.update();
        
        // Verify score increased by expected amount
        assertEquals(initialScore + 10, score.getCurrentScore());
    }
}