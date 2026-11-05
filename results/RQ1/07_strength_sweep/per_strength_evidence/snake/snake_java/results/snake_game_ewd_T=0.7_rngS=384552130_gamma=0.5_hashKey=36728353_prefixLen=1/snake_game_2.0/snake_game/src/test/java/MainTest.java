/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game - this should not throw any exceptions
        game.start();
    }
    
    /**
     * Tests the core rule: snake grows when it eats food.
     */
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the initial snake body size
        int initialSize = game.getSnake().getBody().size();
        
        // Simulate the snake eating food by directly calling the update method
        // which should trigger the snake growth logic
        game.update();
        
        // Get the snake body size after eating food
        int newSize = game.getSnake().getBody().size();
        
        // Verify that the snake grew by one segment
        assert newSize == initialSize + 1 : "Snake should grow by one segment when eating food";
    }
}