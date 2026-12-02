import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This is a simple test to ensure the entry point runs without errors
        Main.main(new String[]{});
        // No assertion needed as long as no exceptions occur and method returns
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Change direction to LEFT, which is an immediate reversal from RIGHT (default)
        game.changeDirection(Main.Direction.LEFT);
        // Move the snake once
        game.move();

        // Check expected state
        Main.Point expectedHead = new Main.Point(3, 2);  // (3,2) after moving RIGHT from (2,2)
        assertEquals(expectedHead, game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Set food at a specific location (3,2)
        game.setFoodPosition(3, 2);
        // Move the snake into the food
        game.move();

        // Check expected state
        Main.Point expectedHead = new Main.Point(3, 2);  // (3,2) after consuming food at (3,2)
        assertEquals(expectedHead, game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());  // Snake length increased after eating food
    }
}