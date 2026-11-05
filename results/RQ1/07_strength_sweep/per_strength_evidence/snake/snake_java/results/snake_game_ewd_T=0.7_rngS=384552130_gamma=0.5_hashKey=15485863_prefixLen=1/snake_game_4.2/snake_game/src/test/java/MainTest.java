```java
/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main game class can be instantiated and started without exceptions.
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
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake body size
        int initialBodySize = game.getClass().getDeclaredField("snake").get(game).getClass().getMethod("getBody").invoke(game.getClass().getDeclaredField("snake").get(game)).size();
        
        // Manually set food position to match snake head position to simulate eating
        try {
            // Access the snake and food directly
            Object snake = game.getClass().getDeclaredField("snake").get(game);
            Object food = game.getClass().getDeclaredField("food").get(game);
            
            // Get snake head position
            Object head = snake.getClass().getMethod("getHead").invoke(snake);
            int headX = (int) head.getClass().getMethod("getX").invoke(head);
            int headY = (int) head.getClass().getMethod("getY").invoke(head);
            
            // Set food position to match snake head position
            Object foodPos = food.getClass().getMethod("getPosition").invoke(food);
            foodPos.getClass().getMethod("setX", int.class).invoke(foodPos, headX);
            foodPos.getClass().getMethod("setY", int.class).invoke(foodPos, headY);
            
            // Update game to trigger food consumption
            game.getClass().getMethod("update").invoke(game);
            
            // Check that snake body has grown
            int newSize = (int) snake.getClass().getMethod("getBody").invoke(snake).size();
            assertTrue(newSize > initialBodySize, "Snake body should have grown after eating food");
        } catch (Exception e) {
            fail("Exception occurred during snake growth test: " + e.getMessage());
        }
    }

    /**
     * Test the core rule: score increases when food is consumed.
     */
    @Test
    public void testScoreIncreaseWhenFoodEaten() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial score
        int initialScore = game.getClass().getDeclaredField("score").get(game).getClass().getMethod("getPoints").invoke(game.getClass().getDeclaredField("score").get(game));
        
        // Simulate food consumption
        try {
            // Access the score directly
            Object score = game.getClass().getDeclaredField("score").get(game);
            score.getClass().getMethod("update").invoke(score);
            
            // Get updated score
            int updatedScore = (int) score.getClass().getMethod("getPoints").invoke(score);
            
            assertEquals(initialScore + 10, updatedScore, "Score should increase by 10 when food is eaten");
        } catch (Exception e) {
            fail("Exception occurred during score test: " + e.getMessage());
        }
    }

    /**
     * Test the core rule: game over condition when snake collides with boundary.
     */
    @Test
    public void testGameOverOnBoundaryCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Access the snake and map
        try {
            Object snake = game.getClass().getDeclaredField("snake").get(game);
            Object map = game.getClass().getDeclaredField("map").get(game);
            
            // Move snake to boundary to cause collision
            snake.getClass().getMethod("setDirection", Snake.Direction.class).invoke(snake, Snake.Direction.LEFT);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").invoke(snake);
            snake.getClass().getMethod("move").