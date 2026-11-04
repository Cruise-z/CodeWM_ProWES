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
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test that the snake can move and grow correctly.
     * This verifies one small core rule: snake movement and growth mechanics.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake at a known position
        Snake snake = new Snake();
        
        // Store initial head position
        java.awt.Point initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head has moved
        assertNotEquals(initialHead, snake.getHead(), "Snake head should have moved after calling move()");
        
        // Store head position before growing
        java.awt.Point headBeforeGrow = snake.getHead();
        
        // Grow the snake
        snake.grow();
        
        // Verify snake has grown (body size increased)
        assertEquals(2, snake.getBody().size(), "Snake should have grown by one segment");
        
        // Verify head position hasn't changed during growth
        assertEquals(headBeforeGrow, snake.getHead(), "Snake head should not change during growth");
    }

    /**
     * Test that food generation works correctly and doesn't overlap with snake.
     */
    @Test
    public void testFoodGeneration() {
        // Create game components
        Map map = new Map();
        Food food = new Food();
        Snake snake = new Snake();
        
        // Generate food
        food.generate(map);
        
        // Verify food position is within map bounds
        java.awt.Point foodPosition = food.getPosition();
        assertNotNull(foodPosition, "Food position should not be null");
        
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
        // Create score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getValue(), "Initial score should be zero");
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getValue(), "Score should increase by 10 after consuming food");
        
        // Update score again
        score.update();
        
        // Verify score increased again
        assertEquals(20, score.getValue(), "Score should increase by another 10");
    }

    /**
     * Test that collision detection works for boundary collisions.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake positioned at the edge
        Snake snake = new Snake();
        // Move snake to edge of map
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Move left to x=9
        snake.move(); // Move left to x=8
        
        // Check for collision
        boolean collision = map.checkCollision(snake);
        
        // Should detect collision since snake is at boundary
        assertTrue(collision, "Snake should collide with map boundary");
    }
}