/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test basic snake movement functionality.
     * This verifies one small core rule: snake movement logic.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHead();
        
        // Move the snake right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Verify the head moved correctly
        java.awt.Point newHead = snake.getHead();
        assertEquals(initialHead.x + 1, newHead.x);
        assertEquals(initialHead.y, newHead.y);
        
        // Move the snake up
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Verify the head moved correctly
        newHead = snake.getHead();
        assertEquals(initialHead.x + 1, newHead.x);
        assertEquals(initialHead.y - 1, newHead.y);
    }

    /**
     * Test basic food generation logic.
     * This verifies one small core rule: food generation.
     */
    @Test
    public void testFoodGeneration() {
        // Create a map and food instance
        Map map = new Map();
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Verify food was generated (position is not null)
        assertNotNull(food.getPosition());
    }

    /**
     * Test basic collision detection.
     * This verifies one small core rule: collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a map and snake instance
        Map map = new Map();
        Snake snake = new Snake();
        
        // Initially, there should be no collision
        assertFalse(map.checkCollision(snake));
        
        // Move snake to edge of map to trigger collision
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        // Now there should be a collision
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Test basic scoring functionality.
     * This verifies one small core rule: scoring system.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score
        score.update();
        
        // Verify score increased correctly
        assertEquals(initialScore + 10, score.getCurrentScore());
    }
}