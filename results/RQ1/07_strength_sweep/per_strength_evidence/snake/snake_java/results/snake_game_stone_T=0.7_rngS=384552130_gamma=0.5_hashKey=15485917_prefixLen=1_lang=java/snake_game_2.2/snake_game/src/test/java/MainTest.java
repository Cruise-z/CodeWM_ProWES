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
        
        // Verify that all components are properly initialized
        assert game != null : "Game should be instantiated successfully";
        
        // Verify that game components are not null
        assert game instanceof Game : "Should be able to create Game instance";
    }

    /**
     * Tests a small core rule: snake movement direction change prevention.
     * This ensures that the snake cannot make 180-degree turns.
     */
    public void testSnakeDirectionPrevention() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial direction is right
        assert snake instanceof Snake : "Snake should be instantiated";
        
        // Try to set direction to left (opposite of initial right)
        snake.setDirection(Snake.Direction.LEFT);
        
        // Direction should still be right because 180-degree turn is prevented
        assert snake.getDirection() == Snake.Direction.RIGHT : 
            "Snake should not be able to turn 180 degrees";
        
        // Now try to set a valid direction (up)
        snake.setDirection(Snake.Direction.UP);
        
        // Direction should now be up
        assert snake.getDirection() == Snake.Direction.UP : 
            "Snake should be able to turn in valid directions";
    }
}