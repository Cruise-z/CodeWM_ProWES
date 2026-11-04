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
        int initialLength = snake.getBody().size();
        
        // Act
        snake.grow();
        int newLength = snake.getBody().size();
        
        // Assert
        assertEquals(initialLength + 1, newLength, "Snake should grow by one segment when grow() is called");
    }

    /**
     * Test that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdateUponFoodConsumption() {
        // Arrange
        Score score = new Score();
        int initialScore = score.getCurrentScore();
        
        // Act
        score.update();
        int newScore = score.getCurrentScore();
        
        // Assert
        assertEquals(initialScore + 10, newScore, "Score should increase by 10 when update() is called");
    }

    /**
     * Test that the food generates at a valid position.
     */
    @Test
    public void testFoodGeneration() {
        // Arrange
        Food food = new Food();
        Map map = new Map();
        
        // Act
        food.generate(map);
        var position = food.getPosition();
        
        // Assert
        assertNotNull(position, "Food position should not be null after generation");
    }

    /**
     * Test that the game map has correct dimensions.
     */
    @Test
    public void testMapDimensions() {
        // Arrange
        Map map = new Map();
        
        // Act
        int width = map.getWidth();
        int height = map.getHeight();
        
        // Assert
        assertEquals(20, width, "Default map width should be 20");
        assertEquals(20, height, "Default map height should be 20");
    }
}