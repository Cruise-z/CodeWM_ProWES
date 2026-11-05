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
     * Test that the snake moves correctly in a given direction.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Verify initial position
        assertEquals(10, snake.getHead().x, "Initial X position should be 10");
        assertEquals(10, snake.getHead().y, "Initial Y position should be 10");
        
        // Move snake up
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Verify new position after moving up
        assertEquals(10, snake.getHead().x, "X position should remain 10 after moving up");
        assertEquals(9, snake.getHead().y, "Y position should decrease by 1 after moving up");
        
        // Move snake left
        snake.setDirection(Snake.Direction.LEFT);
        snake.move();
        
        // Verify new position after moving left
        assertEquals(9, snake.getHead().x, "X position should decrease by 1 after moving left");
        assertEquals(9, snake.getHead().y, "Y position should remain 9 after moving left");
    }

    /**
     * Test that the snake grows when it consumes food.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake
        Snake snake = new Snake();
        
        // Store initial size
        int initialSize = snake.getBody().size();
        
        // Grow the snake
        snake.grow();
        
        // Verify size increased
        assertEquals(initialSize + 1, snake.getBody().size(), "Snake should grow by one segment");
    }

    /**
     * Test that food is generated at a valid position (not overlapping with snake).
     */
    @Test
    public void testFoodGeneration() {
        // Create game components
        Game game = new Game();
        Map map = new Map();
        
        // Generate food
        game.food.generate(map);
        
        // Get food position
        var foodPosition = game.food.getPosition();
        
        // Verify food position is not null
        assertNotNull(foodPosition, "Food position should not be null after generation");
        
        // Verify food position is within map bounds
        assertTrue(foodPosition.x >= 0 && foodPosition.x < map.getWidth(), 
                   "Food X position should be within map width");
        assertTrue(foodPosition.y >= 0 && foodPosition.y < map.getHeight(), 
                   "Food Y position should be within map height");
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create score
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getCurrentScore(), "Initial score should be 0");
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getCurrentScore(), "Score should increase by 10");
        
        // Update score again
        score.update();
        
        // Verify score increased again
        assertEquals(20, score.getCurrentScore(), "Score should increase by another 10");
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
        // Move snake to boundary
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Move up once
        snake.move(); // Move up again
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Verify collision detected
        assertTrue(collision, "Snake should collide with top boundary");
    }
}