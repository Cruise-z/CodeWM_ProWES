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
     * Test that the snake moves correctly in the default direction.
     */
    @Test
    public void testSnakeMovement() {
        // Arrange
        Snake snake = new Snake();
        java.awt.Point initialHead = snake.getHead();
        
        // Act
        snake.move();
        java.awt.Point newHead = snake.getHead();
        
        // Assert
        assertEquals(initialHead.x + 1, newHead.x, "Snake should move right by one unit");
        assertEquals(initialHead.y, newHead.y, "Snake Y coordinate should remain unchanged during right movement");
    }

    /**
     * Test that the snake grows when food is consumed.
     */
    @Test
    public void testSnakeGrowth() {
        // Arrange
        Snake snake = new Snake();
        int initialLength = snake.getBody().size();
        
        // Act
        snake.grow();
        int newLength = snake.getBody().size();
        
        // Assert
        assertEquals(initialLength + 1, newLength, "Snake should grow by one segment");
    }

    /**
     * Test that the score increases correctly when food is consumed.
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

    /**
     * Test that the map correctly detects collisions with boundaries.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Arrange
        Map map = new Map();
        Snake snake = new Snake();
        
        // Move snake outside the boundary
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 15; i++) { // Move left enough to hit boundary
            snake.move();
        }
        
        // Act
        boolean collision = map.checkCollision(snake);
        
        // Assert
        assertTrue(collision, "Snake should collide with map boundary when moving outside");
    }

    /**
     * Test that food generates at a valid position.
     */
    @Test
    public void testFoodGeneration() {
        // Arrange
        Map map = new Map();
        Food food = new Food();
        
        // Act
        food.generate(map);
        java.awt.Point position = food.getPosition();
        
        // Assert
        assertNotNull(position, "Food position should not be null");
        assertTrue(position.x >= 0 && position.x < map.getWidth(), 
                   "Food X position should be within map width");
        assertTrue(position.y >= 0 && position.y < map.getHeight(), 
                   "Food Y position should be within map height");
    }
}