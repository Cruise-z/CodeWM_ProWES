/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should not be null";
        
        // Start the game - this should not throw any exceptions
        game.start();
    }

    /**
     * Tests the basic snake movement functionality.
     * This verifies one small core rule related to snake behavior.
     */
    public void testSnakeMovement() {
        // Create a new snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assert snake != null : "Snake should not be null";
        assert snake.getHead() != null : "Snake head should not be null";
        assert snake.getDirection() == Snake.Direction.RIGHT : "Snake should start facing right";
        
        // Store initial head position
        java.awt.Point initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head has moved
        java.awt.Point newHead = snake.getHead();
        assert !initialHead.equals(newHead) : "Snake head should have moved after calling move()";
        
        // Verify the new head is one step to the right (since initial direction was RIGHT)
        assert newHead.x == initialHead.x + 1 : "Snake should move right by one unit";
        assert newHead.y == initialHead.y : "Y coordinate should remain unchanged when moving right";
    }

    /**
     * Tests that the game can be run through a complete update cycle.
     * This verifies integration of core game components.
     */
    public void testGameUpdateCycle() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should not be null";
        assert game instanceof Game : "Should be able to instantiate Game";
        
        // Call update once to ensure no exceptions occur during basic operation
        game.update();
    }
}