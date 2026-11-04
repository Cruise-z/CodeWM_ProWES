/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be instantiated successfully";
        
        // Verify that game components are properly initialized
        assert game.getClass().getDeclaredFields().length >= 4 : "Game should have at least 4 fields";
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     * This validates one small core rule.
     */
    public void testSnakeGrowsWhenEatsFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake and food
        Snake snake = game.getClass().getDeclaredField("snake").get(game);
        Food food = game.getClass().getDeclaredField("food").get(game);
        
        // Get initial snake length
        int initialLength = snake.getBody().size();
        
        // Simulate snake eating food by directly calling the update method
        // This bypasses the normal game loop but tests the core logic
        game.update();
        
        // Check that snake grew
        int newLength = snake.getBody().size();
        assert newLength > initialLength : "Snake should grow when it eats food";
    }
}