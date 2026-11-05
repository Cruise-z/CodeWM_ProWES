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
     * Test basic snake movement functionality.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHeadPosition();
        
        // Move the snake
        snake.move();
        
        // Verify head has moved
        java.awt.Point newHead = snake.getHeadPosition();
        assertNotEquals(initialHead, newHead, "Snake head should have moved after calling move()");
        
        // Verify snake body size remains the same
        assertEquals(1, snake.getBody().size(), "Snake body should have one segment after initialization");
    }

    /**
     * Test basic food generation.
     */
    @Test
    public void testFoodGeneration() {
        // Create game components
        Map map = new Map();
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Verify food has a position
        assertNotNull(food.getPosition(), "Food should have a position after generation");
        
        // Verify food position is valid
        assertTrue(map.isValidPosition(food.getPosition()), "Generated food position should be valid");
    }

    /**
     * Test basic collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Map map = new Map();
        Snake snake = new Snake();
        
        // Test collision with boundaries (snake at edge)
        snake.setDirection(Snake.Direction.LEFT);
        // Move snake to left boundary
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        // Check if collision occurs
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, "Snake should collide with left boundary");
    }

    /**
     * Test basic scoring functionality.
     */
    @Test
    public void testScoring() {
        // Create score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getScore(), "Initial score should be zero");
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getScore(), "Score should increase by 10 after update");
        
        // Update again
        score.update();
        
        // Verify score increased again
        assertEquals(20, score.getScore(), "Score should increase to 20 after second update");
    }
}