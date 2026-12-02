import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No need for detailed assertions as main just sets up a demo and returns
        Main.main(new String[]{});
        // By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Changing direction to LEFT should be ignored as it is immediate reversal
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // head should be at (3, 2) after moving RIGHT once on a 5x5 grid
        assertEquals(2, headPosition.y);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Setting food at position (3, 2)
        game.setFoodPosition(3, 2);
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // head should be at (3, 2) after consuming food
        assertEquals(2, headPosition.y);
        assertEquals(1, game.getScore()); // score should be 1 after consuming food
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength()); // length should grow to 3 after consuming food
    }
}