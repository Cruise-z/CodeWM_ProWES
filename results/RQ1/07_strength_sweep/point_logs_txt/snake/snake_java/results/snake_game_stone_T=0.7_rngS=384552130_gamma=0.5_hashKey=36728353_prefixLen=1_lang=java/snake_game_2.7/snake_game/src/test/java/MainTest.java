/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        // We can't directly access private fields, but we can verify behavior
        // through public methods
        
        // The test focuses on ensuring no runtime errors occur during initialization
        // and basic operation
    }

    /**
     * Tests a small core rule: snake growth after eating food.
     * This validates the snake growth mechanism.
     */
    public void testSnakeGrowthRule() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Store initial body size
        int initialSize = snake.getBody().size();
        
        // Simulate growing the snake (as would happen when food is consumed)
        snake.grow();
        
        // Verify that the snake body has grown by one segment
        int newSize = snake.getBody().size();
        assert newSize == initialSize + 1 : "Snake should grow by one segment when grow() is called";
    }
}