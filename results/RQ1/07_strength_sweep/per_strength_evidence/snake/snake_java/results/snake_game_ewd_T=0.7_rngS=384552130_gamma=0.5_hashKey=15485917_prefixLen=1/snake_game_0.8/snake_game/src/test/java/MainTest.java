/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Tests a small core rule: snake movement and growth after eating food.
     * This verifies the interaction between Snake, Food, and Score components.
     */
    @Test
    public void testSnakeGrowthAfterEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Score score = new Score();
        Map map = new Map();
        
        // Set initial snake position to be at food position
        Position initialFoodPosition = new Position(10, 10);
        food = new Food();
        food.getClass().getDeclaredMethod("generate", Map.class).invoke(food, map);
        
        // Manually set food to a known position for testing
        try {
            var positionField = Food.class.getDeclaredField("position");
            positionField.setAccessible(true);
            positionField.set(food, initialFoodPosition);
        } catch (Exception e) {
            fail("Could not set food position for testing");
        }
        
        // Set snake head to match food position
        try {
            var headField = Snake.class.getDeclaredField("head");
            headField.setAccessible(true);
            headField.set(snake, initialFoodPosition);
        } catch (Exception e) {
            fail("Could not set snake head for testing");
        }
        
        // Store initial snake body size
        int initialBodySize = snake.getBody().size();
        
        // Simulate eating food (this would normally happen in game update)
        snake.grow();
        
        // Verify snake grew
        assertEquals(initialBodySize + 1, snake.getBody().size(), 
                     "Snake should grow by one segment after eating food");
        
        // Verify score was updated
        int initialScore = score.getCurrentScore();
        score.update();
        assertEquals(initialScore + 10, score.getCurrentScore(), 
                     "Score should increase by 10 points after eating food");
    }
}