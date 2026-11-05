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
        // Create a new Game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
        
        // Test that start method executes without throwing exceptions
        assertDoesNotThrow(() -> game.start());
    }

    /**
     * Test one small core rule: snake growth when eating food.
     * This verifies the core game logic for food consumption.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Create a game instance with our components
        Game game = new Game();
        
        // Manually set the game's components to our test instances
        try {
            var snakeField = Game.class.getDeclaredField("snake");
            snakeField.setAccessible(true);
            snakeField.set(game, snake);
            
            var foodField = Game.class.getDeclaredField("food");
            foodField.setAccessible(true);
            foodField.set(game, food);
            
            var mapField = Game.class.getDeclaredField("map");
            mapField.setAccessible(true);
            mapField.set(game, map);
            
            var scoreField = Game.class.getDeclaredField("score");
            scoreField.setAccessible(true);
            scoreField.set(game, score);
        } catch (Exception e) {
            fail("Failed to inject test components into game: " + e.getMessage());
        }
        
        // Store initial snake length
        int initialLength = snake.getLength();
        
        // Simulate food being at the same position as snake head
        // This is a simplified test - in a real scenario we'd need to
        // manipulate the positions to match
        try {
            // Force food position to match snake head position
            var foodPosField = Food.class.getDeclaredField("position");
            foodPosField.setAccessible(true);
            
            var snakePos = snake.getPosition();
            foodPosField.set(food, snakePos);
            
            // Call update to trigger food consumption logic
            game.update();
            
            // Check that snake grew
            assertTrue(snake.getLength() > initialLength, 
                     "Snake should have grown after eating food");
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}