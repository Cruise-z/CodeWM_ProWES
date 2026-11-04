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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop without UI,
        // we verify that the game components are correctly wired
        // by checking their existence and basic functionality
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test one small core rule: snake movement direction change prevention.
     * This ensures that the snake cannot make 180-degree turns.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial direction
        Direction initialDirection = snake.getDirection();
        
        // Try to set opposite direction (should be prevented)
        Direction oppositeDirection = getOppositeDirection(initialDirection);
        snake.setDirection(oppositeDirection);
        
        // Direction should remain unchanged
        assertEquals(initialDirection, snake.getDirection());
        
        // Try to set same direction (should be allowed)
        snake.setDirection(initialDirection);
        assertEquals(initialDirection, snake.getDirection());
        
        // Try to set perpendicular direction (should be allowed)
        Direction perpendicularDirection = getPerpendicularDirection(initialDirection);
        snake.setDirection(perpendicularDirection);
        assertEquals(perpendicularDirection, snake.getDirection());
    }

    /**
     * Helper method to get the opposite direction.
     */
    private Direction getOppositeDirection(Direction direction) {
        switch (direction) {
            case UP: return Direction.DOWN;
            case DOWN: return Direction.UP;
            case LEFT: return Direction.RIGHT;
            case RIGHT: return Direction.LEFT;
            default: return direction;
        }
    }

    /**
     * Helper method to get a perpendicular direction.
     */
    private Direction getPerpendicularDirection(Direction direction) {
        switch (direction) {
            case UP:
            case DOWN: return Direction.LEFT;
            case LEFT:
            case RIGHT: return Direction.UP;
            default: return direction;
        }
    }

    /**
     * Test basic snake growth functionality.
     * This verifies that the snake grows when instructed.
     */
    @Test
    public void testSnakeGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        
        // Grow the snake
        snake.grow();
        
        // Body size should increase by 1
        assertEquals(initialSize + 1, snake.getBody().size());
    }

    /**
     * Test basic food generation.
     * This verifies that food can be generated on the map.
     */
    @Test
    public void testFoodGeneration() {
        // Create game components
        Map map = new Map();
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Verify food position is within map bounds
        Position pos = food.getPosition();
        assertTrue(pos.x >= 0 && pos.x < map.getWidth());
        assertTrue(pos.y >= 0 && pos.y < map.getHeight());
    }

    /**
     * Test basic score update functionality.
     * This verifies that score increases when updated.
     */
    @Test
    public void testScoreUpdate() {
        // Create score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score
        score.update();
        
        // Score should increase by 10
        assertEquals(initialScore + 10, score.getCurrentScore());
    }
}