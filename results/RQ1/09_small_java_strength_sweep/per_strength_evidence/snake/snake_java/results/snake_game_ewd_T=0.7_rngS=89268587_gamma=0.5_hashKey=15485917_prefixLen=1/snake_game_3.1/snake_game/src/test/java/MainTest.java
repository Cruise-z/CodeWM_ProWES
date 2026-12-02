import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply checks that the entry point runs without errors
        Main.main(new String[]{});
        // No additional assertions needed as per contract
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Change direction to LEFT, which is an immediate reversal and should be ignored
        game.changeDirection(Main.Direction.LEFT);
        
        // Move the snake
        game.move();
        
        // Assert that the direction remains RIGHT and head position is updated correctly
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Moved right from (2, 2) to (3, 2)
        assertEquals(2, headPosition.y);
        
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Place food at position (3, 2)
        game.setFoodPosition(3, 2);
        
        // Move the snake towards the food
        game.move();
        
        // Assert that the score is incremented, snake length increased, and head position is at food
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength()); // Snake length increased to 3
    }
}