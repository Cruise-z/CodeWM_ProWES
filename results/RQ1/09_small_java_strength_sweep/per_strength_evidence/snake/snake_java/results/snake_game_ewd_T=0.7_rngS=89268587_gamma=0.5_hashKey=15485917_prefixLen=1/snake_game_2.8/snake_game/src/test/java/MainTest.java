import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply checks that the entry point runs without errors
        Main.main(new String[]{});
        // No assertion needed as long as no exceptions are thrown
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Initially, the direction is RIGHT and head position is (2, 2)
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        
        // Changing direction to LEFT should be ignored
        game.changeDirection(Main.Direction.LEFT);
        
        // Move the snake once in the current direction (RIGHT)
        game.move();
        
        // After moving, the head should be at (3, 2) since LEFT was ignored
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        
        // Score should be 0, game should not be over, and length should be 2
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Place food at (3, 2)
        game.setFoodPosition(3, 2);
        
        // Move the snake once in the current direction (RIGHT)
        game.move();
        
        // After moving, the head should be at (3, 2) since it landed on the food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        
        // Score should be 1, game should not be over, and length should be 3
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}