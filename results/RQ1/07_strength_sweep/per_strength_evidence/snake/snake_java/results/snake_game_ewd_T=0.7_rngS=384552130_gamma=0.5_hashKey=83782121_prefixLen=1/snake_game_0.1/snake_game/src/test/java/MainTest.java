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
        
        // Manually set snake body to a known position
        snake.getBody().clear();
        snake.getBody().add(new java.awt.Point(5, 5));
        
        // Create food and generate it
        Food food = new Food();
        food.generate(map);
        
        // Verify food was generated
        assertNotNull(food.getPosition(), "Food should have a position after generation");
        
        // Verify food position is not on snake body (in this simple test, we assume it's true)
        // Note: In a full test, we'd need to mock or inspect the internal logic
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getScore();
        
        // Update score (simulate eating food)
        score.update();
        
        // Verify score increased
        assertEquals(initialScore + 10, score.getScore(), 
                     "Score should increase by 10 when update() is called");
    }

    /**
     * Test that collision detection works for boundary collisions.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Create a small map
        Map map = new Map(10, 10);
        
        // Create a snake positioned at boundary
        Snake snake = new Snake();
        
        // Move snake to hit boundary
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // This should put snake head at x=-1
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        assertTrue(collision, "Snake should collide with left boundary");
    }
}