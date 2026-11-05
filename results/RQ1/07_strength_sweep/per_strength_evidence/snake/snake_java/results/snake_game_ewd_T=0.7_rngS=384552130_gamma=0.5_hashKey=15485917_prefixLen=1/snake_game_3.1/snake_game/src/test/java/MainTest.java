/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates the basic runtime wiring.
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
        
        // Reset the game to initial state
        game.resetGame();
        
        // Get the initial snake body size
        int initialSize = game.getSnake().getBody().size();
        
        // Simulate the snake eating food by directly manipulating the game state
        // This is a simplified test - in a full implementation, we'd need proper game loop
        // But we can at least verify the grow method works
        
        // Get the snake and food
        Snake snake = game.getSnake();
        Food food = game.getFood();
        
        // Manually set food position to match snake head to simulate eating
        // This bypasses the normal game loop but tests the core behavior
        java.awt.Point head = snake.getHead();
        food.setPosition(head);
        
        // Call grow directly
        snake.grow();
        
        // Verify snake has grown
        int newSize = snake.getBody().size();
        assert newSize == initialSize + 1 : "Snake should have grown by one segment";
    }
}