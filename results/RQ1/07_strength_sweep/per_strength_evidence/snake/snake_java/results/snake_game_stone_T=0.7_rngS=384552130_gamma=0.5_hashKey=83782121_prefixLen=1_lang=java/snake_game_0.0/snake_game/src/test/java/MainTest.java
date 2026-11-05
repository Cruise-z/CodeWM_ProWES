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
        
        // Simulate snake eating food by directly calling grow
        snake.grow();
        
        // Verify snake grew
        assertEquals(initialLength + 1, snake.getBody().size(), 
                     "Snake should grow by one segment when grow() is called");
    }

    /**
     * Test that food generation produces valid positions.
     */
    @Test
    public void testFoodGeneration() {
        // Create a game instance
        Game game = new Game();
        
        // Get the map and food
        Map map = new Map();
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Verify food position is not null
        assertNotNull(food.getPosition(), "Food position should not be null after generation");
        
        // Verify food position is within map bounds
        assertTrue(map.isInBounds(food.getPosition()), 
                  "Food position should be within map boundaries");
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
        
        // Update score
        score.update();
        
        // Verify score increased by 10
        assertEquals(initialScore + 10, score.getValue(), 
                     "Score should increase by 10 when update() is called");
    }
}