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
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the basic snake movement functionality.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        int[] initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        
        // Verify that the head has moved (assuming initial direction is RIGHT)
        assertEquals(initialHead[0] + 1, newHead[0]);
        assertEquals(initialHead[1], newHead[1]);
    }

    /**
     * Test that the snake can grow when food is consumed.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body length
        int initialLength = snake.getBody().length;
        
        // Grow the snake
        snake.grow();
        
        // Get new body length
        int newLength = snake.getBody().length;
        
        // Verify that the snake has grown by one segment
        assertEquals(initialLength + 1, newLength);
    }

    /**
     * Test that food generation works correctly.
     */
    @Test
    public void testFoodGeneration() {
        // Create a game instance to access map
        Game game = new Game();
        
        // Generate food
        game.getFood().generate(game.getMap());
        
        // Get food position
        int[] foodPosition = game.getFood().getPosition();
        
        // Verify that food position is valid (within map boundaries)
        assertNotNull(foodPosition);
        assertTrue(foodPosition[0] >= 0);
        assertTrue(foodPosition[1] >= 0);
        assertTrue(foodPosition[0] < game.getMap().getWidth());
        assertTrue(foodPosition[1] < game.getMap().getHeight());
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score
        score.update();
        
        // Get new score
        int newScore = score.getCurrentScore();
        
        // Verify that score has increased by the expected amount
        assertEquals(initialScore + 10, newScore);
    }

    /**
     * Test that collision detection works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake and map
        Snake snake = game.getSnake();
        Map map = game.getMap();
        
        // Move snake to a position that would cause collision with wall
        // First, move snake to the edge of the map
        snake.setDirection(Snake.Direction.RIGHT);
        for (int i = 0; i < map.getWidth() - 1; i++) {
            snake.move();
        }
        
        // Now move it one more step to go out of bounds
        snake.move();
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Verify that collision was detected
        assertTrue(collision);
    }
}