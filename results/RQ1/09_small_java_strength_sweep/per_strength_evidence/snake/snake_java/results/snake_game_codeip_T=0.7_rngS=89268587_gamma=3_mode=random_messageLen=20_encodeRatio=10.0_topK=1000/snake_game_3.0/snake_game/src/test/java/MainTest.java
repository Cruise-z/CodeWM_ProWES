
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test the main entrypoint behavior
    @Test
    public void testMainEntrypoint() {
        // Call Main.main with empty args
        Main.main(new String[]{});
        // Since the main method is deterministic and does not have any side effects, we only assert it returns normally
    }

    // Test direction reversal is ignored and movement proceeds deterministically
    @Test
    public void testDirectionReversalIgnored() {
        // Fixture
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Action
        game.changeDirection(Main.Direction.LEFT); // Attempt reverse direction
        game.move(); // Move right (default direction)
        // Assertions
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    // Test food consumption increases score and length, head lands on food
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Action
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.changeDirection(Main.Direction.RIGHT); // Change direction right
        game.move(); // Move right to consume food
        // Assertions
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }
}