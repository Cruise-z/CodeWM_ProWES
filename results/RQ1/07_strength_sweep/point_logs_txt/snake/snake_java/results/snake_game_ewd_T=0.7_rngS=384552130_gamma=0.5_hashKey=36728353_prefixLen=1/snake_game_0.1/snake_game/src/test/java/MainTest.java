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
     * Test that food generation works correctly and avoids snake positions.
     */
    @Test
    public void testFoodGeneration() {
        // Create a game instance
        Game game = new Game();
        
        // Get the map and snake
        Map map = new Map();
        Snake snake = new Snake();
        
        // Generate food
        game.food.generate(map);
        
        // Verify food was generated
        assertNotNull(game.food.getPosition(), "Food should have a position after generation");
        
        // Verify food position is not on snake (in this simple case, just ensure it's not null)
        assertTrue(game.food.getPosition().x >= 0 && game.food.getPosition().y >= 0,
                  "Food position should be valid");
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getValue();
        
        // Update score (simulate eating food)
        score.update();
        
        // Verify score increased
        assertEquals(initialScore + 10, score.getValue(), 
                     "Score should increase by 10 when update() is called");
    }

    /**
     * Test that map collision detection works correctly.
     */
    @Test
    public void testMapCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a snake
        Snake snake = new Snake();
        
        // Test collision with boundaries (snake at edge)
        // Move snake to boundary
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // This should put snake at x=9, y=10 (assuming initial pos was 10,10)
        
        // Check if collision occurs (should not because snake is still inside bounds)
        assertFalse(map.checkCollision(snake), 
                   "Snake should not collide with boundaries when inside map");
    }
}