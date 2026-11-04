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
        assertEquals(initialHead.x + 1, afterMoveHead.x, "Head should move right by 1 unit");
        assertEquals(initialHead.y, afterMoveHead.y, "Head y-coordinate should remain unchanged");
        
        // Act - grow the snake
        snake.grow();
        var bodyAfterGrow = snake.getBody();
        
        // Assert - snake should have grown by one segment
        assertEquals(2, bodyAfterGrow.size(), "Snake should have 2 segments after growing");
    }

    /**
     * Test that food generation works correctly.
     */
    @Test
    public void testFoodGeneration() {
        // Arrange
        Map map = new Map();
        Food food = new Food();
        
        // Act
        food.generate(map);
        var foodPosition = food.getPosition();
        
        // Assert
        assertNotNull(foodPosition, "Food position should not be null after generation");
        assertTrue(map.isInBounds(foodPosition), "Generated food should be within map bounds");
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Arrange
        Score score = new Score();
        
        // Store initial score
        int initialScore = score.getValue();
        
        // Act
        score.update();
        int updatedScore = score.getValue();
        
        // Assert
        assertEquals(initialScore + 10, updatedScore, "Score should increase by 10 when food is consumed");
    }

    /**
     * Test that collision detection works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Arrange
        Map map = new Map();
        Snake snake = new Snake();
        
        // Act & Assert
        assertFalse(map.checkCollision(snake), "Initially, snake should not collide with anything");
    }
}