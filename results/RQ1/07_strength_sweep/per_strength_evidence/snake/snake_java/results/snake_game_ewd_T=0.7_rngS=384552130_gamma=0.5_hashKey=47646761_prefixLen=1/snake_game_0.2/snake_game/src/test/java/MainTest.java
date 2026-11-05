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
        
        // Verify that game can be started (no exceptions thrown)
        assertDoesNotThrow(() -> game.start(), "Game start should not throw exceptions");
    }

    /**
     * Test the basic snake movement functionality.
     * This verifies one small core rule: snake moves in the correct direction.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Get new head position
        java.awt.Point newHead = snake.getHead();
        
        // Verify that the snake moved right (default direction)
        assertEquals(initialHead.x + 1, newHead.x, "Snake should move right by 1 unit");
        assertEquals(initialHead.y, newHead.y, "Snake y coordinate should remain unchanged when moving right");
    }

    /**
     * Test that the snake grows when food is consumed.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        
        // Grow the snake
        snake.grow();
        
        // Get new body size
        int newSize = snake.getBody().size();
        
        // Verify that the snake grew by one segment
        assertEquals(initialSize + 1, newSize, "Snake should grow by one segment");
    }

    /**
     * Test that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getValue();
        
        // Update score (simulating food consumption)
        score.update();
        
        // Get new score
        int newScore = score.getValue();
        
        // Verify that the score increased by 10
        assertEquals(initialScore + 10, newScore, "Score should increase by 10 points");
    }

    /**
     * Test that the game properly detects collisions.
     */
    @Test
    public void testCollisionDetection() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake and position it at the boundary
        Snake snake = new Snake();
        
        // Move snake to the boundary to cause collision
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // This should cause a boundary collision
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Verify that collision was detected
        assertTrue(collision, "Boundary collision should be detected");
    }
}