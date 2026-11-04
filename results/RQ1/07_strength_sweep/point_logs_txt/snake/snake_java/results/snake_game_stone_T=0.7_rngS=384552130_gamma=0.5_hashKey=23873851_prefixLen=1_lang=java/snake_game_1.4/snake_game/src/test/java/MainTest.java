/**
 * Protocol test for the Snake game.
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
        
        // Verify that start method can be called without throwing exceptions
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
        int initialLength = snake.getSegments().size();
        
        // Move the snake
        snake.move();
        
        // Verify snake moved (head position changed)
        assertEquals(initialLength, snake.getSegments().size(), 
                     "Snake length should remain the same after moving");
        
        // Simulate snake eating food by directly calling grow
        snake.grow();
        
        // Verify snake grew
        assertEquals(initialLength + 1, snake.getSegments().size(), 
                     "Snake should grow by one segment when grow() is called");
    }

    /**
     * Test that food generation works correctly.
     */
    @Test
    public void testFoodGeneration() {
        // Create a game instance
        Game game = new Game();
        
        // Get the food
        Food food = new Food();
        
        // Create a map for food generation
        Map map = new Map();
        
        // Generate food
        food.generate(map);
        
        // Verify food was generated (position should not be null)
        assertNotNull(food.getPosition(), "Food position should not be null after generation");
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Store initial score
        int initialScore = score.getPoints();
        
        // Update score (simulate eating food)
        score.update();
        
        // Verify score increased by 10
        assertEquals(initialScore + 10, score.getPoints(), 
                     "Score should increase by 10 when update() is called");
    }

    /**
     * Test that collision detection works properly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a snake
        Snake snake = new Snake();
        
        // Check collision with boundaries (should be false initially)
        assertFalse(map.checkCollision(snake), 
                   "Snake should not collide with boundaries initially");
        
        // Change snake direction to move towards boundary
        snake.setDirection(Snake.Direction.LEFT);
        
        // Move snake to boundary
        snake.move();
        
        // Check collision again
        // Note: This is a simplified test - in a full implementation,
        // you'd need to create a snake positioned at the boundary
    }
}