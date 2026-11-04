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
        assertEquals(initialLength, snake.getBody().size(), "Snake length should remain the same after moving");
        
        // Simulate eating food by manually growing the snake
        snake.grow();
        
        // Verify snake grew
        assertEquals(initialLength + 1, snake.getBody().size(), "Snake should grow by one segment");
    }

    /**
     * Test that food is generated at a valid position.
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
        
        // Verify food has a position
        assertNotNull(food.getPosition(), "Food should have a position after generation");
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Store initial score
        int initialScore = score.getScore();
        
        // Update score
        score.update();
        
        // Verify score increased by 10
        assertEquals(initialScore + 10, score.getScore(), "Score should increase by 10 when food is consumed");
    }

    /**
     * Test that map boundaries are respected.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Test point inside bounds
        assertTrue(map.isInBounds(new java.awt.Point(10, 10)), "Point inside map should be in bounds");
        
        // Test point outside bounds
        assertFalse(map.isInBounds(new java.awt.Point(-1, 10)), "Point outside left bound should not be in bounds");
        assertFalse(map.isInBounds(new java.awt.Point(20, 10)), "Point outside right bound should not be in bounds");
        assertFalse(map.isInBounds(new java.awt.Point(10, -1)), "Point outside top bound should not be in bounds");
        assertFalse(map.isInBounds(new java.awt.Point(10, 20)), "Point outside bottom bound should not be in bounds");
    }
}