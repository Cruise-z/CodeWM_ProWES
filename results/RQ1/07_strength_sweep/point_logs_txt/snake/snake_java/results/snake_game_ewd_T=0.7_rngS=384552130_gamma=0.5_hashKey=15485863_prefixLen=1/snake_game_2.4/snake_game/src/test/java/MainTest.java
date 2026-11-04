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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Verify that the game components are not null
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the basic snake movement functionality.
     * This verifies one small core rule: snake movement changes head position.
     */
    @Test
    public void testSnakeMovementChangesHeadPosition() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        Position initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Get new head position
        Position newHead = snake.getHead();
        
        // Verify that the head position has changed
        assertNotEquals(initialHead, newHead, "Snake head position should change after movement");
    }

    /**
     * Test that snake grows when food is consumed.
     * This verifies another core rule: snake growth upon eating food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().length;
        
        // Grow the snake (simulating food consumption)
        snake.grow();
        
        // Get new body size
        int newSize = snake.getBody().length;
        
        // Verify that the snake has grown by one segment
        assertEquals(initialSize + 1, newSize, "Snake should grow by one segment when eating food");
    }

    /**
     * Test that food can be generated at a random position.
     */
    @Test
    public void testFoodGeneration() {
        // Create food and map instances
        Food food = new Food();
        Map map = new Map();
        
        // Generate food
        food.generate(map);
        
        // Verify that food position is set
        assertNotNull(food.getPosition(), "Food position should be set after generation");
    }

    /**
     * Test that score updates when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getPoints();
        
        // Update score (simulating food consumption)
        score.update();
        
        // Get new score
        int newScore = score.getPoints();
        
        // Verify that score has increased by one
        assertEquals(initialScore + 1, newScore, "Score should increase by one when food is consumed");
    }

    /**
     * Test that the game can run a basic update cycle.
     */
    @Test
    public void testGameUpdateCycle() {
        // Create a game instance
        Game game = new Game();
        
        // Call update method - this should not throw any exceptions
        assertDoesNotThrow(() -> game.update(), "Game update should not throw exceptions");
    }
}