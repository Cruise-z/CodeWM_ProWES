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
        assertDoesNotThrow(() -> game.start(), "Game should start without throwing exception");
    }

    /**
     * Test that the snake can move and grow correctly.
     * This verifies one small core rule: snake growth upon eating food.
     */
    @Test
    public void testSnakeGrowthUponEatingFood() {
        // Arrange
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Initialize food position to be at snake's head position to trigger growth
        // We need to manually set food position for testing
        food.generate(map);
        
        // Move snake to food position to simulate eating
        snake.setDirection(new java.awt.Point(1, 0)); // Move right
        snake.move(); // Move once to get closer to food
        
        // Simulate food being eaten by setting snake head to food position
        java.awt.Point originalHead = snake.getHead();
        java.awt.Point foodPosition = food.getPosition();
        
        // Manually adjust snake head to match food position for testing
        snake.getBody().set(0, foodPosition);
        
        // Store original size
        int originalSize = snake.getBody().size();
        
        // Act
        snake.grow();
        
        // Assert
        assertEquals(originalSize + 1, snake.getBody().size(), 
            "Snake should grow by one segment when grow() is called");
    }

    /**
     * Test that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Arrange
        Score score = new Score();
        int initialScore = score.getValue();
        
        // Act
        score.update();
        
        // Assert
        assertEquals(initialScore + 1, score.getValue(),
            "Score should increase by 1 when update() is called");
    }

    /**
     * Test that collision detection works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Arrange
        Snake snake = new Snake();
        Map map = new Map();
        
        // Set snake to be at boundary to test collision
        snake.setDirection(new java.awt.Point(-1, 0)); // Move left
        snake.move(); // Move to boundary
        
        // Act
        boolean collision = map.checkCollision(snake);
        
        // Assert
        assertTrue(collision, "Snake should detect collision with boundary");
    }
}