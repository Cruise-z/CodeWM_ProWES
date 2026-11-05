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
        
        // Reset the game to ensure a clean state
        game.resetGame();
        
        // Get the initial snake body size
        int initialSize = game.snake.getBody().size();
        
        // Simulate the snake eating food by directly manipulating the game state
        // First, we need to make sure the food is at the snake's head position
        game.food.generate(game.map);
        
        // Move the snake so its head is at the food position
        game.snake.setDirection(Snake.Direction.RIGHT);
        game.snake.move();
        
        // Now check if the snake has grown after eating
        int newSize = game.snake.getBody().size();
        
        // Verify that the snake grew by one segment
        assert newSize == initialSize + 1 : "Snake should grow by one segment when eating food";
    }
}