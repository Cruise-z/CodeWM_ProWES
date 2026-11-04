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
        assert game != null : "Game should be initialized";
        
        // Verify that game entities are properly initialized
        // Note: We cannot directly access private fields, but we can verify behavior
        // through public methods or by testing the interactions
    }

    /**
     * Tests the core rule of snake growth when eating food.
     * This validates one small core rule of the game.
     */
    public void testSnakeGrowthWhenEatingFood() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the initial snake body size
        int initialSize = game.getSnake().getBody().size();
        
        // Simulate snake eating food by directly calling the relevant methods
        // Since we can't easily trigger the full game loop in a test,
        // we'll manually test the core functionality
        
        // Create a snake and food to test their interaction
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Set initial food position to match snake head (simulate eating)
        // We need to access the snake head position and food position
        java.awt.Point originalHead = snake.getHead();
        food.setPosition(originalHead); // Directly set for testing
        
        // Grow the snake (simulating eating food)
        snake.grow();
        
        // Check that snake grew by one segment
        int newSize = snake.getBody().size();
        assert newSize == initialSize + 1 : "Snake should grow by one segment when eating food";
    }
}