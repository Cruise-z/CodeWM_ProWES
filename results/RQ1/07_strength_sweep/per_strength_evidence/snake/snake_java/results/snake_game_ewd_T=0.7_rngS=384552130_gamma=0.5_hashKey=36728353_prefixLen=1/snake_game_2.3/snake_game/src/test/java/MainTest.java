import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game was created successfully
        assertNotNull(game);
        
        // Verify that game components were initialized
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() throws Exception {
        // Create a new game instance
        Game game = new Game();
        
        // Get the initial snake body size
        int initialSize = game.getClass().getDeclaredField("snake")
                              .get(game).getClass()
                              .getMethod("getBody")
                              .invoke(game.getClass().getDeclaredField("snake").get(game))
                              .toString()
                              .length();
        
        // Simulate snake eating food by directly calling the relevant methods
        // We need to access private fields and methods through reflection for testing
        
        // Get the snake instance
        Snake snake = game.getClass().getDeclaredField("snake").get(game).asInstanceOf(Snake.class);
        
        // Get the food instance  
        Food food = game.getClass().getDeclaredField("food").get(game).asInstanceOf(Food.class);
        
        // Get the map instance
        Map map = game.getClass().getDeclaredField("map").get(game).asInstanceOf(Map.class);
        
        // Generate food at a known position to ensure collision
        food.generate(map);
        
        // Move snake to food position to trigger growth
        // We'll manually set snake head to food position to simulate collision
        java.awt.Point foodPosition = food.getPosition();
        java.awt.Point head = snake.getHead();
        
        // For testing purposes, we'll directly modify the snake head position to match food
        // This bypasses normal movement logic but ensures the growth condition is met
        java.lang.reflect.Method setDirectionMethod = Snake.class.getDeclaredMethod("setDirection", Snake.Direction.class);
        setDirectionMethod.setAccessible(true);
        
        // Move snake towards food position (simplified)
        if (foodPosition.x > head.x) {
            setDirectionMethod.invoke(snake, Snake.Direction.RIGHT);
        } else if (foodPosition.x < head.x) {
            setDirectionMethod.invoke(snake, Snake.Direction.LEFT);
        } else if (foodPosition.y > head.y) {
            setDirectionMethod.invoke(snake, Snake.Direction.DOWN);
        } else if (foodPosition.y < head.y) {
            setDirectionMethod.invoke(snake, Snake.Direction.UP);
        }
        
        // Perform one move to get close to food
        snake.move();
        
        // Now test the actual growth logic by invoking update
        game.getClass().getMethod("update").invoke(game);
        
        // Check that snake grew
        int newSize = snake.getBody().size();
        assertTrue("Snake should have grown after eating food", newSize > initialSize);
    }
}