import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply verifies that the entry point runs without errors
        Main.main(new String[]{});
        // Since there are no side effects and no external IO, we just ensure it completes successfully
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Initially, the direction is RIGHT, changing it to LEFT should be ignored
        game.changeDirection(Main.Direction.LEFT);
        
        // Move the snake once
        game.move();
        
        // Verify that the head position is (3, 2) after the move
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        
        // Verify score, game-over, and length remain as expected
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Place food at (3, 2)
        game.setFoodPosition(3, 2);
        
        // Move the snake once, which should land on the food
        game.move();
        
        // Verify that the head position is (3, 2) after the move
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        
        // Verify that the score increased to 1, length increased to 3, and game-over is still false
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}