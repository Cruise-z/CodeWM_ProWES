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
        
        // Move the snake
        snake.move();
        
        // Get new head position
        int[] newHead = snake.getHead();
        
        // Verify that head position has changed (movement occurred)
        assertNotEquals(initialHead[0], newHead[0]);// X coordinate should change
        assertNotEquals(initialHead[1], newHead[1]);// Y coordinate should change
    }

    /**
     * Test that the snake grows when food is consumed.
     * This verifies another core rule: snake growth upon food consumption.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body length
        int initialLength = snake.getBody().length;
        
        // Grow the snake (simulating food consumption)
        snake.grow();
        
        // Get new body length
        int newLength = snake.getBody().length;
        
        // Verify that snake grew by one segment
        assertEquals(initialLength + 1, newLength);
    }

    /**
     * Test that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdateWhenFoodConsumed() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score (simulating food consumption)
        score.update();
        
        // Get new score
        int newScore = score.getCurrentScore();
        
        // Verify that score increased by expected amount
        assertEquals(initialScore + 10, newScore);
    }

    /**
     * Test that the food generates at a valid position.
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
     * Test that the map correctly detects boundary collisions.
     */
    @Test
    public void testMapBoundaryCollisionDetection() {
        // Create a snake positioned at the boundary
        Snake snake = new Snake();
        
        // Modify snake head position to be at boundary
        // This assumes the default map is 20x20, so position 0,0 is valid
        // But let's create a snake that would hit the boundary
        snake.setDirection(Direction.LEFT); // Move left
        
        // Move snake multiple times to ensure it goes out of bounds
        snake.move(); // Move once
        snake.move(); // Move again
        
        // Create a map instance
        Map map = new Map();
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Since snake is moved outside map bounds, collision should be detected
        assertTrue(collision);
    }

    /**
     * Test the complete game flow from initialization to update.
     */
    @Test
    public void testCompleteGameFlow() {
        // Create a game instance
        Game game = new Game();
        
        // Verify game components were created
        assertNotNull(game);
        
        // Verify that we can call update without throwing exceptions
        assertDoesNotThrow(() -> game.update());
    }
}