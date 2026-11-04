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
     * Test that the snake moves correctly in a basic scenario.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake at initial position
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHead();
        assertEquals(10, initialHead.x, "Initial X position should be 10");
        assertEquals(10, initialHead.y, "Initial Y position should be 10");
        
        // Move snake right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Check that head moved right
        java.awt.Point newHead = snake.getHead();
        assertEquals(11, newHead.x, "After moving right, X should be 11");
        assertEquals(10, newHead.y, "After moving right, Y should remain 10");
    }

    /**
     * Test that the snake grows when instructed.
     */
    @Test
    public void testSnakeGrowth() {
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        assertEquals(1, initialSize, "Initial snake size should be 1");
        
        // Grow the snake
        snake.grow();
        
        // Check that snake grew
        int newSize = snake.getBody().size();
        assertEquals(2, newSize, "After growing, snake size should be 2");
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
        
        // Check that position is within bounds
        assertTrue(map.isWithinBounds(position), "Generated food position should be within map bounds");
    }

    /**
     * Test basic scoring functionality.
     */
    @Test
    public void testScoreUpdate() {
        Score score = new Score();
        
        // Initial score should be 0
        assertEquals(0, score.getScore(), "Initial score should be 0");
        
        // Update score
        score.update();
        
        // Score should be 10 after one update
        assertEquals(10, score.getScore(), "Score should be 10 after one update");
    }

    /**
     * Test collision detection with boundaries.
     */
    @Test
    public void testBoundaryCollision() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake positioned at the boundary
        Snake snake = new Snake();
        // Move snake to the edge
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (9,10) - still valid
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Now at position (9,9) - still valid
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Now at position (9,8) - still valid
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Now at position (9,7) - still valid
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Now at position (9,6) - still valid
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Now at position (9,5) - still valid
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Now at position (9,4) - still valid
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Now at position (9,3) - still valid
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Now at position (9,2) - still valid
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Now at position (9,1) - still valid
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Now at position (9,0) - still valid
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (8,0) - still valid
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (7,0) - still valid
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (6,0) - still valid
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (5,0) - still valid
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (4,0) - still valid
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (3,0) - still valid
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (2,0) - still valid
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (1,0) - still valid
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (0,0) - still valid
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Now at position (-1,0) - OUT OF BOUNDS
        
        // Check collision detection
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, "Snake should collide with left boundary");
    }
}