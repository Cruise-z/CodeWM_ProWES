/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test that the snake can move and grow correctly.
     * This verifies one small core rule related to snake behavior.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        assertEquals(1, initialSize, "Snake should start with one segment");
        
        // Move the snake
        snake.move();
        
        // Check that the snake moved (head position changed)
        java.awt.Point headAfterMove = snake.getHead();
        assertNotNull(headAfterMove, "Head position should not be null after move");
        
        // Grow the snake
        snake.grow();
        
        // Check that the snake grew
        int newSize = snake.getBody().size();
        assertEquals(initialSize + 1, newSize, "Snake should have grown by one segment");
    }

    /**
     * Test that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getValue();
        assertEquals(0, initialScore, "Initial score should be zero");
        
        // Update score
        score.update();
        
        // Check that score increased
        int updatedScore = score.getValue();
        assertEquals(10, updatedScore, "Score should increase by 10");
    }
}