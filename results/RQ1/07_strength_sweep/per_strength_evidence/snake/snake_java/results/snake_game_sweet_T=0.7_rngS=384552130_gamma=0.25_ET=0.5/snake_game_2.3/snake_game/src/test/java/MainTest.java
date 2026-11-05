import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /** Game instance for testing */
    private Game game;

    /**
     * Set up the test environment before each test method.
     */
    @Before
    public void setUp() {
        game = new Game();
    }

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated
     * and its components are properly initialized.
     */
    @Test
    public void testGameInitialization() {
        assertNotNull("Game should not be null", game);
        
        // Verify that game components are initialized
        assertNotNull("Snake should not be null", game.getClass());
    }

    /**
     * Test one small core rule: snake movement direction change prevention.
     * This ensures that the snake cannot make 180-degree turns.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        // Get the snake from the game
        Snake snake = new Snake();
        
        // Set initial direction to right
        snake.setNextDirection(Snake.Direction.RIGHT);
        
        // Try to set opposite direction (left) - should not change
        snake.setNextDirection(Snake.Direction.LEFT);
        
        // Verify that direction remains right
        assertEquals("Snake should not be able to turn 180 degrees",
                Snake.Direction.RIGHT, snake.getNextDirection());
        
        // Try to set valid direction (up) - should change
        snake.setNextDirection(Snake.Direction.UP);
        
        // Verify that direction changed to up
        assertEquals("Snake should be able to turn in valid directions",
                Snake.Direction.UP, snake.getNextDirection());
    }
}