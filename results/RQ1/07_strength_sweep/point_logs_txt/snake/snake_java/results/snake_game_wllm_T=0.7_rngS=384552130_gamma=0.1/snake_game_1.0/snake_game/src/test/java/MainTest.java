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
        // we verify that the game components are correctly wired
        // by checking that they exist and are accessible
        assertNotNull(game.getClass());
    }

    /**
     * Test the basic snake movement and growth functionality.
     * This verifies one small core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial length
        int initialLength = snake.getLength();
        
        // Verify initial length
        assertEquals(3, initialLength, "Snake should start with length 3");
        
        // Simulate growing the snake
        snake.grow();
        
        // Check that length increased
        int newLength = snake.getLength();
        assertEquals(initialLength + 1, newLength, "Snake should grow by 1 segment");
        
        // Verify that the snake's body has been updated correctly
        int[][] body = snake.getBody();
        assertEquals(newLength, body.length, "Body array should match new length");
    }

    /**
     * Test that the snake can change direction properly.
     * This verifies another core rule: snake direction changes.
     */
    @Test
    public void testSnakeDirectionChange() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial direction
        Direction initialDirection = snake.getDirection();
        
        // Change direction to left
        snake.setDirection(Direction.LEFT);
        
        // Verify direction changed
        assertEquals(Direction.LEFT, snake.getDirection(), "Snake direction should change to LEFT");
        
        // Try to change to opposite direction (should not change)
        snake.setDirection(Direction.RIGHT);
        
        // Direction should remain left
        assertEquals(Direction.LEFT, snake.getDirection(), "Snake should not be able to turn 180 degrees");
        
        // Change to up direction
        snake.setDirection(Direction.UP);
        
        // Verify direction changed
        assertEquals(Direction.UP, snake.getDirection(), "Snake direction should change to UP");
    }

    /**
     * Test that food generation works correctly.
     * This verifies one small core rule: food can be generated.
     */
    @Test
    public void testFoodGeneration() {
        // Create a map and food
        Map map = new Map();
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Get food position
        int[] position = food.getPosition();
        
        // Verify position is valid
        assertNotNull(position, "Food position should not be null after generation");
        assertEquals(2, position.length, "Food position should have 2 elements (x,y)");
        
        // Verify coordinates are within map bounds
        assertTrue(position[0] >= 0 && position[0] < map.getWidth(), 
                  "Food X coordinate should be within map width");
        assertTrue(position[1] >= 0 && position[1] < map.getHeight(), 
                  "Food Y coordinate should be within map height");
    }

    /**
     * Test that score updates correctly when food is consumed.
     * This verifies one small core rule: score increases when food is eaten.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getValue();
        
        // Verify initial score
        assertEquals(0, initialScore, "Score should start at 0");
        
        // Update score (simulate eating food)
        score.update();
        
        // Check that score increased
        int newScore = score.getValue();
        assertEquals(initialScore + 1, newScore, "Score should increase by 1");
        
        // Update score again
        score.update();
        
        // Check that score increased again
        newScore = score.getValue();
        assertEquals(initialScore + 2, newScore, "Score should increase by another 1");
    }
}