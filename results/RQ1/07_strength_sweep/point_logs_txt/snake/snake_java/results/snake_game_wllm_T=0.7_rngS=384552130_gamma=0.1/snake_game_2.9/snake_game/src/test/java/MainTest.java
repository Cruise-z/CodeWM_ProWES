/**
 * Test class for the Snake game protocol.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
        
        // Test that start method doesn't throw exceptions
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Test one small core rule: snake movement and collision detection.
     * This test verifies that the snake can move and that collisions are detected correctly.
     */
    @Test
    public void testSnakeMovementAndCollisionDetection() {
        // Create game components
        Snake snake = new Snake();
        Map map = new Map(20, 20);
        
        // Verify initial state
        assertEquals(new Position(10, 10), snake.getPosition());
        assertEquals(1, snake.getLength());
        
        // Test snake movement
        Position initialPosition = snake.getPosition();
        snake.setDirection(Direction.UP);
        snake.move();
        
        // Verify position changed correctly
        assertEquals(new Position(10, 9), snake.getPosition());
        
        // Test collision detection with walls
        // Move snake to edge of map
        snake = new Snake();
        snake.setDirection(Direction.LEFT);
        // Move snake to left edge
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        assertTrue(map.checkCollision(snake));
        
        // Test self collision
        snake = new Snake();
        snake.setDirection(Direction.RIGHT);
        snake.move(); // Move right once
        snake.setDirection(Direction.DOWN);
        snake.move(); // Move down once
        snake.setDirection(Direction.LEFT);
        snake.move(); // Move left once - this should cause self collision
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Test food generation and consumption.
     * This test verifies that food can be generated and consumed correctly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create game components
        Food food = new Food();
        Map map = new Map(20, 20);
        
        // Verify initial state
        assertEquals(new Position(0, 0), food.getPosition());
        
        // Test food generation
        food.generate(map);
        assertNotNull(food.getPosition());
        assertTrue(food.getPosition().x >= 0 && food.getPosition().x < map.getWidth());
        assertTrue(food.getPosition().y >= 0 && food.getPosition().y < map.getHeight());
        
        // Test consumption (just verify method doesn't throw exception)
        assertDoesNotThrow(() -> food.consume());
    }

    /**
     * Test score update functionality.
     * This test verifies that the score is updated correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create game components
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getPoints());
        
        // Test score update
        score.update();
        assertEquals(10, score.getPoints());
        
        score.update();
        assertEquals(20, score.getPoints());
    }
}