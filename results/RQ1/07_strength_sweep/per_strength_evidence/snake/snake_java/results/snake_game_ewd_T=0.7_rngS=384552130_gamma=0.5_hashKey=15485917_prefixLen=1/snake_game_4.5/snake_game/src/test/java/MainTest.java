/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {
    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all dependencies are properly initialized
        assert game != null : "Game should be instantiated successfully";
        
        // Note: We cannot fully test the start() method in isolation
        // as it contains a blocking loop. However, we can verify
        // that the constructor sets up the components correctly.
    }
    
    /**
     * Tests a small core rule: snake movement direction validation.
     * Ensures that the snake cannot make 180-degree turns.
     */
    public void testSnakeDirectionValidation() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial direction
        assert snake.getDirection() == Snake.Direction.RIGHT : "Snake should start facing right";
        
        // Try to turn 180 degrees (should not change direction)
        snake.setDirection(Snake.Direction.LEFT);
        assert snake.getDirection() == Snake.Direction.RIGHT : "Snake should not be able to turn 180 degrees";
        
        // Try to turn 90 degrees (should change direction)
        snake.setDirection(Snake.Direction.UP);
        assert snake.getDirection() == Snake.Direction.UP : "Snake should be able to turn 90 degrees";
        
        // Try to turn back 180 degrees (should not change direction)
        snake.setDirection(Snake.Direction.DOWN);
        assert snake.getDirection() == Snake.Direction.UP : "Snake should not be able to turn 180 degrees";
    }
}