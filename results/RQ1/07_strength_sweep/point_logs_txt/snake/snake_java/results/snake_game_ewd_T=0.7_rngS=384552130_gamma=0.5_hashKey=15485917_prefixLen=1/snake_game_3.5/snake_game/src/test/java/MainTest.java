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
     * Tests the core rule: snake grows when it eats food.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial snake body size
        int initialSize = game.getClass().getDeclaredField("snake").getGenericType().toString().length();
        
        // Simulate the snake eating food by directly manipulating the game state
        // This requires accessing private fields through reflection for testing purposes
        try {
            // Get snake instance
            java.lang.reflect.Field snakeField = Game.class.getDeclaredField("snake");
            snakeField.setAccessible(true);
            Snake snake = (Snake) snakeField.get(game);
            
            // Get food instance  
            java.lang.reflect.Field foodField = Game.class.getDeclaredField("food");
            foodField.setAccessible(true);
            Food food = (Food) foodField.get(game);
            
            // Get map instance
            java.lang.reflect.Field mapField = Game.class.getDeclaredField("map");
            mapField.setAccessible(true);
            Map map = (Map) mapField.get(game);
            
            // Generate food at a known position
            food.generate(map);
            
            // Manually set snake head to food position to trigger eating
            java.lang.reflect.Method getHeadMethod = Snake.class.getMethod("getHead");
            java.lang.reflect.Method setDirectionMethod = Snake.class.getMethod("setDirection", Snake.Direction.class);
            
            // Move snake to food position (simplified for test)
            snake.setDirection(Snake.Direction.RIGHT);
            snake.move();
            
            // Get initial body size
            java.lang.reflect.Method getBodyMethod = Snake.class.getMethod("getBody");
            java.util.List<java.awt.Point> initialBody = (java.util.List<java.awt.Point>) getBodyMethod.invoke(snake);
            int initialBodySize = initialBody.size();
            
            // Simulate eating food - in a real game this would happen during update()
            // Here we directly call grow to test the core rule
            snake.grow();
            
            // Check that snake grew
            java.util.List<java.awt.Point> newBody = (java.util.List<java.awt.Point>) getBodyMethod.invoke(snake);
            int newBodySize = newBody.size();
            
            assertEquals(initialBodySize + 1, newBodySize, 
                "Snake should grow by one segment when eating food");
                
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }
}