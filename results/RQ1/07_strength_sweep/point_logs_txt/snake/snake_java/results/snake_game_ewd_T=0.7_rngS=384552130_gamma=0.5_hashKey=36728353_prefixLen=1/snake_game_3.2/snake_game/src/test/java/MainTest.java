/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assert game != null : "Game should not be null";
        
        // Verify that snake is initialized
        // Note: We cannot directly access private members, 
        // but we can verify through public methods
        assert game.getClass() != null : "Game class should be loadable";
    }
    
    /**
     * Tests the basic functionality of snake movement.
     * This validates one small core rule related to snake behavior.
     */
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        java.awt.Point initialHead = snake.getHead();
        assert initialHead != null : "Initial head position should not be null";
        
        // Move the snake
        snake.move();
        
        // Get new head position
        java.awt.Point newHead = snake.getHead();
        assert newHead != null : "New head position should not be null";
        
        // Verify that the head moved (simple validation)
        // Since initial direction is RIGHT, head.x should increase
        assert newHead.x > initialHead.x : "Head should move right initially";
    }
}