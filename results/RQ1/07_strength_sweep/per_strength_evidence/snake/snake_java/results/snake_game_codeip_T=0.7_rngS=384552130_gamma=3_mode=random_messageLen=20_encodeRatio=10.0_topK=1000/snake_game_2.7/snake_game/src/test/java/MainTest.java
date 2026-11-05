/**
 * Protocol test for the Snake game.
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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Since start() calls update(), we can verify the basic setup works
        // We don't actually run the full game loop, but ensure no NPEs occur
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Test basic snake movement functionality.
     * This verifies one small core rule: snake moves in the correct direction.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake at default position
        Snake snake = new Snake();
        
        // Get initial position
        int[] initialPosition = snake.getHeadPosition();
        int initialX = initialPosition[0];
        int initialY = initialPosition[1];
        
        // Move snake up
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Verify position changed correctly
        int[] newPosition = snake.getHeadPosition();
        assertEquals(initialX, newPosition[0], "X coordinate should remain unchanged when moving up");
        assertEquals(initialY - 1, newPosition[1], "Y coordinate should decrease by 1 when moving up");
        
        // Move snake left
        snake.setDirection(Snake.Direction.LEFT);
        snake.move();
        
        // Verify position changed correctly
        newPosition = snake.getHeadPosition();
        assertEquals(initialX - 1, newPosition[0], "X coordinate should decrease by 1 when moving left");
        assertEquals(initialY - 1, newPosition[1], "Y coordinate should remain unchanged when moving left");
        
        // Move snake down
        snake.setDirection(Snake.Direction.DOWN);
        snake.move();
        
        // Verify position changed correctly
        newPosition = snake.getHeadPosition();
        assertEquals(initialX - 1, newPosition[0], "X coordinate should remain unchanged when moving down");
        assertEquals(initialY, newPosition[1], "Y coordinate should increase by 1 when moving down");
        
        // Move snake right
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        
        // Verify position changed correctly
        newPosition = snake.getHeadPosition();
        assertEquals(initialX, newPosition[0], "X coordinate should increase by 1 when moving right");
        assertEquals(initialY, newPosition[1], "Y coordinate should remain unchanged when moving right");
    }

    /**
     * Test food generation logic.
     * Ensures food is generated within map boundaries.
     */
    @Test
    public void testFoodGeneration() {
        // Create a map and food
        Map map = new Map();
        Food food = new Food();
        
        // Generate food multiple times to ensure it stays within bounds
        for (int i = 0; i < 100; i++) {
            food.generate(map);
            int[] position = food.getPosition();
            int x = position[0];
            int y = position[1];
            
            // Verify position is within map boundaries
            assertTrue(x >= 0 && x < map.getWidth(), "Food X coordinate should be within map width");
            assertTrue(y >= 0 && y < map.getHeight(), "Food Y coordinate should be within map height");
        }
    }

    /**
     * Test collision detection.
     * Verifies that out-of-bounds positions are correctly identified as collisions.
     */
    @Test
    public void testCollisionDetection() {
        // Create a small map
        Map map = new Map(5, 5);
        
        // Create a snake at a valid position
        Snake snake = new Snake();
        snake.setDirection(Snake.Direction.RIGHT);
        
        // Test valid positions (should not collide)
        assertFalse(map.checkCollision(new int[]{0, 0}), "Position (0,0) should not collide on 5x5 map");
        assertFalse(map.checkCollision(new int[]{4, 4}), "Position (4,4) should not collide on 5x5 map");
        assertFalse(map.checkCollision(new int[]{2, 2}), "Position (2,2) should not collide on 5x5 map");
        
        // Test invalid positions (should collide)
        assertTrue(map.checkCollision(new int[]{-1, 0}), "Position (-1,0) should collide");
        assertTrue(map.checkCollision(new int[]{0, -1}), "Position (0,-1) should collide");
        assertTrue(map.checkCollision(new int[]{5, 0}), "Position (5,0) should collide");
        assertTrue(map.checkCollision(new int[]{0, 5}), "Position (0,5) should collide");
        
        // Test edge cases
        assertTrue(map.checkCollision(null), "Null position should collide");
        assertTrue(map.checkCollision(new int[]{0}), "Invalid array length should collide");
    }

    /**
     * Test score update functionality.
     * Ensures score increments correctly when updated.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score object
        Score score = new Score();
        
        // Initial score should be 0
        assertEquals(0, score.getPoints(), "Initial score should be 0");
        
        // Update score multiple times
        score.update();
        assertEquals(10, score.getPoints(), "Score should be 10 after first update");
        
        score.update();
        assertEquals(20, score.getPoints(), "Score should be 20 after second update");
        
        score.update();
        assertEquals(30, score.getPoints(), "Score should be 30 after third update");
    }
}