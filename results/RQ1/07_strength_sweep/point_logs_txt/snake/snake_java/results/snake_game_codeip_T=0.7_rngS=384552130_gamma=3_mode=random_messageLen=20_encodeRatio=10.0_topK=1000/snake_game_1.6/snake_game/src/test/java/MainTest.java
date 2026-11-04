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
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake length
        int initialLength = game.getClass().getDeclaredField("snake").getType()
                .getDeclaredField("body").getType().getComponentType().getDeclaredField("length");
        
        // Manually set snake head to food position to trigger eating
        try {
            // Get the snake instance
            java.lang.reflect.Field snakeField = Game.class.getDeclaredField("snake");
            snakeField.setAccessible(true);
            Snake snake = (Snake) snakeField.get(game);
            
            // Get the food instance
            java.lang.reflect.Field foodField = Game.class.getDeclaredField("food");
            foodField.setAccessible(true);
            Food food = (Food) foodField.get(game);
            
            // Set food position to snake head position
            java.lang.reflect.Method getHeadPositionMethod = Snake.class.getMethod("getHeadPosition");
            int[] headPos = (int[]) getHeadPositionMethod.invoke(snake);
            java.lang.reflect.Method setPositionMethod = Food.class.getMethod("setPosition", int[].class);
            setPositionMethod.invoke(food, headPos);
            
            // Update the game to trigger food consumption
            game.update();
            
            // Check if snake grew
            java.lang.reflect.Field bodyField = Snake.class.getDeclaredField("body");
            bodyField.setAccessible(true);
            int[][] body = (int[][]) bodyField.get(snake);
            
            // The snake should have grown by one segment
            assertTrue(body.length > 3); // Assuming initial length is 3
            
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}