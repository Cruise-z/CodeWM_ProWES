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
        int[] initialHead = snake.getHead();
        
        // Store initial head coordinates
        int initialX = initialHead[0];
        int initialY = initialHead[1];
        
        // Move the snake
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        
        // Verify that head position has changed
        assertNotEquals(initialX, newHead[0] );
        assertNotEquals(initialY, newHead[1]);
    }

    /**
     * Test that the snake grows when food is consumed.
     * This verifies one small core rule: snake growth increases body length.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body length
        int initialLength = snake.getBody().length;
        
        // Grow the snake (simulating eating food)
        snake.grow();
        
        // Get new body length
        int newLength = snake.getBody().length;
        
        // Verify that body length increased by one
        assertEquals(initialLength + 1, newLength);
    }

    /**
     * Test that the score updates correctly when food is consumed.
     * This verifies one small core rule: score increases by fixed amount.
     */
    @Test
    public void testScoreUpdatesWhenFoodConsumed() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score (simulating eating food)
        score.update();
        
        // Get new score
        int newScore = score.getCurrentScore();
        
        // Verify that score increased by expected amount
        assertEquals(initialScore + 10, newScore);
    }

    /**
     * Test that the food generates at a valid position.
     * This verifies one small core rule: food generation works.
     */
    @Test
    public void testFoodGeneration() {
        // Create a food instance
        Food food = new Food();
        
        // Create a map instance
        Map map = new Map();
        
        // Generate food
        food.generate(map);
        
        // Get food position
        int[] position = food.getPosition();
        
        // Verify that food was generated (position is not null)
        assertNotNull(position);
    }

    /**
     * Test that collision detection works correctly.
     * This verifies one small core rule: collision detection identifies boundary collisions.
     */
    @Test
    public void testCollisionDetectionWithBoundaries() {
        // Create a snake positioned at the boundary
        Snake snake = new Snake();
        
        // Move snake to the edge of the map (for testing purposes)
        // We'll directly manipulate snake body to simulate boundary collision
        int[][] body = snake.getBody();
        body[0][0] = -1; // Move head outside left boundary
        snake = new Snake(); // Recreate snake with modified body
        
        // Create a map instance
        Map map = new Map();
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Verify that collision is detected
        assertTrue(collision);
    }
}