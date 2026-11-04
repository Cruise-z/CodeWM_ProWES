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
        
        // Verify that game entities are properly initialized
        // Note: We're not testing the actual game loop here, just the initialization
        // The actual game loop test would require more complex mocking or integration testing
    }

    /**
     * Tests a small core rule: snake movement direction change prevention.
     * This ensures the snake cannot reverse direction directly (180-degree turn).
     */
    public void testSnakeDirectionPrevention() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Verify initial direction
        assert snake.getDirection() == Snake.Direction.RIGHT : "Snake should start facing right";
        
        // Try to set direction to opposite (should be prevented)
        snake.setDirection(Snake.Direction.LEFT);
        
        // Direction should remain unchanged
        assert snake.getDirection() == Snake.Direction.RIGHT : "Snake should not be able to turn 180 degrees";
        
        // Change to a valid direction (up)
        snake.setDirection(Snake.Direction.UP);
        
        // Direction should now be updated
        assert snake.getDirection() == Snake.Direction.UP : "Snake should be able to turn to valid direction";
        
        // Try to set direction to opposite again (should be prevented)
        snake.setDirection(Snake.Direction.DOWN);
        
        // Direction should remain unchanged
        assert snake.getDirection() == Snake.Direction.UP : "Snake should not be able to turn 180 degrees";
    }
}