/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates basic runtime wiring.
     */
    public void testGameStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game - this should not throw any exceptions
        game.start();
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     * This validates one small core rule.
     */
    public void testSnakeGrowth() {
        // Create a new game instance
        Game game = new Game();
        
        // Reset the game to ensure a clean state
        game.resetGame();
        
        // Get the initial snake body size
        int initialSize = game.snake.getBody().size();
        
        // Simulate the snake eating food by directly manipulating the game state
        // This is a simplified test - in a real scenario, you'd need proper game loop
        // But we're testing the core rule here
        
        // Manually grow the snake (simulating food consumption)
        game.snake.grow();
        
        // Check that the snake has grown
        int newSize = game.snake.getBody().size();
        assert newSize == initialSize + 1 : "Snake should have grown by one segment";
    }
}