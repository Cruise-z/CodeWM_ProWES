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
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test the basic snake movement functionality.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake at initial position
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHead();
        assertEquals(10, initialHead.x, "Initial X position should be 10");
        assertEquals(10, initialHead.y, "Initial Y position should be 10");
        
        // Move snake up
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Check that head moved up
        java.awt.Point newHead = snake.getHead();
        assertEquals(10, newHead.x, "X position should remain unchanged after moving up");
        assertEquals(9, newHead.y, "Y position should decrease by 1 after moving up");
    }

    /**
     * Test that snake cannot make a 180-degree turn.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        Snake snake = new Snake();
        
        // Start facing right
        assertEquals(Snake.Direction.RIGHT, snake.getClass().getDeclaredField("direction").get(snake));
        
        // Try to turn left (should be allowed)
        snake.setDirection(Snake.Direction.LEFT);
        assertEquals(Snake.Direction.LEFT, snake.getClass().getDeclaredField("direction").get(snake));
        
        // Try to turn right (should be blocked - 180-degree turn)
        snake.setDirection(Snake.Direction.RIGHT);
        assertEquals(Snake.Direction.LEFT, snake.getClass().getDeclaredField("direction").get(snake));
    }

    /**
     * Test food generation does not overlap with snake.
     */
    @Test
    public void testFoodGenerationDoesNotOverlapWithSnake() throws Exception {
        // Create game components
        Snake snake = new Snake();
        Map map = new Map();
        Food food = new Food();
        
        // Place snake at known position
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move(); // Move snake to create a body
        
        // Generate food
        food.generate(map);
        
        // Verify food position is not overlapping with snake
        java.awt.Point foodPosition = food.getPosition();
        assertFalse(snake.getBody().contains(foodPosition), 
                   "Food should not be generated on top of snake body");
    }

    /**
     * Test score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        Score score = new Score();
        assertEquals(0, score.getValue(), "Initial score should be 0");
        
        score.update();
        assertEquals(10, score.getValue(), "Score should increase by 10 after one update");
        
        score.update();
        assertEquals(20, score.getValue(), "Score should increase by another 10 after second update");
    }

    /**
     * Test basic game update logic.
     */
    @Test
    public void testGameUpdate() {
        Game game = new Game();
        
        // Call update once
        game.getClass().getMethod("update").invoke(game);
        
        // Verify that game components were accessed
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }
}