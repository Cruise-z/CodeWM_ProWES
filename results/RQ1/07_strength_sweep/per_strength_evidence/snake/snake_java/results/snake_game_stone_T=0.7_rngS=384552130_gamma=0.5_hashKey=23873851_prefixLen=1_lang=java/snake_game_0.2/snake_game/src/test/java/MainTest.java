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
     * Test that the snake moves correctly in the default direction.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake at initial position
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHead();
        assertEquals(10, initialHead.x, "Initial X position should be 10");
        assertEquals(10, initialHead.y, "Initial Y position should be 10");
        
        // Move the snake
        snake.move();
        
        // Check that head moved one step to the right (default direction)
        java.awt.Point newHead = snake.getHead();
        assertEquals(11, newHead.x, "After moving, X position should be 11");
        assertEquals(10, newHead.y, "After moving, Y position should be 10");
    }

    /**
     * Test that the snake grows when instructed to.
     */
    @Test
    public void testSnakeGrowth() {
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        
        // Grow the snake
        snake.grow();
        
        // Check that body size increased by one
        int newSize = snake.getBody().size();
        assertEquals(initialSize + 1, newSize, "Snake should grow by one segment");
    }

    /**
     * Test that the snake cannot make a 180-degree turn.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        Snake snake = new Snake();
        
        // Set initial direction to RIGHT
        assertEquals(Snake.Direction.RIGHT, snake.getClass().getDeclaredField("direction").get(snake));
        
        // Try to turn left (valid)
        snake.setDirection(Snake.Direction.LEFT);
        assertEquals(Snake.Direction.LEFT, snake.getClass().getDeclaredField("direction").get(snake));
        
        // Try to turn right (invalid - 180-degree turn)
        snake.setDirection(Snake.Direction.RIGHT);
        // Direction should remain LEFT
        assertEquals(Snake.Direction.LEFT, snake.getClass().getDeclaredField("direction").get(snake));
    }

    /**
     * Test that food generates at a valid position.
     */
    @Test
    public void testFoodGeneration() {
        // Create a simple map for testing
        Map map = new Map(20, 20);
        
        // Create food
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Check that food has a position
        java.awt.Point position = food.getPosition();
        assertNotNull(position, "Food should have a position after generation");
        
        // Check that position is within map bounds
        assertTrue(map.isWithinBounds(position), "Food position should be within map bounds");
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getValue();
        assertEquals(0, initialScore, "Initial score should be 0");
        
        // Update score
        score.update();
        
        // Check that score increased by 10
        int newScore = score.getValue();
        assertEquals(10, newScore, "Score should increase by 10");
    }

    /**
     * Test that map boundaries are properly defined.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map(20, 20);
        
        // Check dimensions
        assertEquals(20, map.getWidth(), "Map width should be 20");
        assertEquals(20, map.getHeight(), "Map height should be 20");
        
        // Check that points within bounds are considered valid
        java.awt.Point withinBounds = new java.awt.Point(10, 10);
        assertTrue(map.isWithinBounds(withinBounds), "Point (10,10) should be within bounds");
        
        // Check that points outside bounds are considered invalid
        java.awt.Point outsideBounds = new java.awt.Point(-1, 10);
        assertFalse(map.isWithinBounds(outsideBounds), "Point (-1,10) should be outside bounds");
    }

    /**
     * Test that collision detection works for boundary collisions.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake positioned at the boundary
        Snake snake = new Snake();
        
        // Move snake to the edge of the map
        // Set snake head to position (5,2) which is outside the map (0-4 range)
        // We'll directly manipulate the snake's body to test collision
        java.util.List<java.awt.Point> body = snake.getBody();
        body.clear();
        body.add(new java.awt.Point(5, 2)); // This is outside the 0-4 range
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, "Snake should collide with boundary when head is outside map");
    }
}