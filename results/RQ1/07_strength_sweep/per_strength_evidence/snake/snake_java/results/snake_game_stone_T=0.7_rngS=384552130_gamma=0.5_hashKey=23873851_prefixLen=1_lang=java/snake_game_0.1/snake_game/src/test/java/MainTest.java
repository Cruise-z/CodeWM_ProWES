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
        // Arrange
        Game game = new Game();
        
        // Act & Assert
        assertDoesNotThrow(() -> game.start(), "Game should start without throwing an exception");
    }

    /**
     * Test that the snake can move and grow correctly.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Arrange
        Snake snake = new Snake();
        
        // Store initial head position
        var initialHead = snake.getHead();
        
        // Act
        snake.move();
        var afterMoveHead = snake.getHead();
        
        // Assert - head should have moved right (default direction)
        assertEquals(initialHead.x + 1, afterMoveHead.x, "Head should move one step to the right");
        assertEquals(initialHead.y, afterMoveHead.y, "Head y-coordinate should remain the same");
        
        // Act - grow the snake
        snake.grow();
        var bodyAfterGrow = snake.getBody();
        
        // Assert - snake should have grown by one segment
        assertEquals(2, bodyAfterGrow.size(), "Snake should have 2 segments after growing");
    }

    /**
     * Test that food generation works correctly and avoids snake positions.
     */
    @Test
    public void testFoodGeneration() {
        // Arrange
        Map map = new Map(10, 10);
        Food food = new Food();
        Snake snake = new Snake();
        
        // Set snake at a known position
        snake.setDirection(Snake.Direction.UP);
        snake.move(); // Move snake to create a body
        
        // Act
        food.generate(map);
        var foodPosition = food.getPosition();
        
        // Assert - food should not be on snake
        assertFalse(snake.getBody().contains(foodPosition), "Food should not be generated on snake");
    }

    /**
     * Test that collision detection works for boundary collisions.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Arrange
        Map map = new Map(5, 5);
        Snake snake = new Snake();
        
        // Move snake outside boundary
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        // Act
        boolean collision = map.checkCollision(snake);
        
        // Assert
        assertTrue(collision, "Should detect collision with map boundary");
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Arrange
        Score score = new Score();
        int initialScore = score.getValue();
        
        // Act
        score.update();
        int newScore = score.getValue();
        
        // Assert
        assertEquals(initialScore + 10, newScore, "Score should increase by 10 points");
    }
}