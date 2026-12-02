
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test the main entrypoint behavior
    @Test
    public void testMainEntrypoint() {
        // Call Main.main with empty args
        Main.main(new String[]{});
        // Since the main method is deterministic and does not have any side effects, we only assert that no exceptions are thrown.
        // This test ensures that the main method returns normally without any unexpected behavior.
    }

    // Test direction reversal is ignored and movement proceeds deterministically
    @Test
    public void testDirectionReversalIgnored() {
        // Fixture
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Change direction to LEFT (immediate opposite of RIGHT)
        game.changeDirection(Main.Direction.LEFT);
        // Move the snake
        game.move();
        // Assertions
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "After move(), head is at (3,2)");
        assertEquals(0, game.getScore(), "Score should remain 0");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2");
    }

    // Test food consumption increases score and length, head lands on food
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        // Move the snake to consume food
        game.move();
        // Assertions
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "After move(), head is at (3,2)");
        assertEquals(1, game.getScore(), "Score should increase to 1");
        assertEquals(3, game.getSnakeLength(), "Snake length should grow to 3");
        assertFalse(game.isGameOver(), "Game should not be over");
    }
}