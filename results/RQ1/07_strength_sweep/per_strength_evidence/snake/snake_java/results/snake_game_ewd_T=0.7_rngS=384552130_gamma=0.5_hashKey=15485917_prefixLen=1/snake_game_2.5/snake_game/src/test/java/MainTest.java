/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Start the game - this should not throw any exceptions
        game.start();
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     * This validates one small core rule functionality.
     */
    public void testSnakeGrowthOnFoodConsumption() {
        // Create a new game instance
        Game game = new Game();
        
        // Initialize game state
        game.initializeGameState();
        
        // Get initial snake body size
        int initialSize = game.snake.getBody().size();
        
        // Simulate food consumption by directly manipulating the game state
        // Set food position to snake head position to trigger growth
        game.food.position = game.snake.getHead();
        
        // Update game to process food consumption
        game.update();
        
        // Get snake body size after consumption
        int newSize = game.snake.getBody().size();
        
        // Verify that the snake grew by one segment
        assert newSize == initialSize + 1 : "Snake should grow by one segment when eating food";
    }
}