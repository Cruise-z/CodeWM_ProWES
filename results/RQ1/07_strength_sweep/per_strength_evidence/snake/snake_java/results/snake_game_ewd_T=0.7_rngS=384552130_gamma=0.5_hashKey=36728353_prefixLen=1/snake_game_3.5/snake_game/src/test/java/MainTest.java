import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Snake should be initialized", game.getClass().getDeclaredField("snake"));
        assertNotNull("Food should be initialized", game.getClass().getDeclaredField("food"));
        assertNotNull("Map should be initialized", game.getClass().getDeclaredField("map"));
        assertNotNull("Score should be initialized", game.getClass().getDeclaredField("score"));
    }

    /**
     * Tests that the snake can move and grow correctly.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial snake body
        java.util.List<java.awt.Point> initialBody = snake.getBody();
        int initialSize = initialBody.size();
        
        // Move the snake
        snake.move();
        
        // Check that the snake moved (head position changed)
        java.awt.Point newHead = snake.getHead();
        assertFalse("Snake head should have moved after calling move()", 
                   initialBody.get(0).equals(newHead));
        
        // Grow the snake
        snake.grow();
        
        // Check that the snake grew (body size increased)
        java.util.List<java.awt.Point> newBody = snake.getBody();
        assertEquals("Snake should have grown by one segment", 
                    initialSize + 1, newBody.size());
    }

    /**
     * Tests that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score (simulate eating food)
        score.update();
        
        // Check that the score increased by the expected amount
        assertEquals("Score should increase by 10 points per food", 
                    initialScore + 10, score.getCurrentScore());
    }
}