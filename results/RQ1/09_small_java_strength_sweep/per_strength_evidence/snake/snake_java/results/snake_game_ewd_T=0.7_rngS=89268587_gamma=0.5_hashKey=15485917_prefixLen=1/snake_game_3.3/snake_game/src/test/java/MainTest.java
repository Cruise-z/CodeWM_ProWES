import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This is a simple test to ensure the entry point runs without exceptions
        Main.main(new String[]{});
        // No external IO, System.exit, or side effects expected
        assertTrue(true, "Main.main should run without throwing and returning normally.");
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Initial direction is RIGHT; trying to move LEFT should be ignored
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y, "Head should move right to (3,2) after ignoring LEFT.");

        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after a valid move ignoring reversal request.");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Setting food at a specific location that the snake will move onto
        game.setFoodPosition(3, 2);

        // Snake starts at [(2,2) head, (1,2) tail]; initial direction is RIGHT
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y, "Head should be at (3,2) after consuming food.");

        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore(), "Score should be 1 after consuming food.");
        assertEquals(3, game.getSnakeLength(), "Snake length should grow to 3 after consuming food.");
    }
}