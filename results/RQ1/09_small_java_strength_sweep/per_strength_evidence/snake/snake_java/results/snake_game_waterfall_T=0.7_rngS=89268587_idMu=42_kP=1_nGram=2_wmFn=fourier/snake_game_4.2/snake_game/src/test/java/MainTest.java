import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Call Main.main with empty arguments
        Main.main(new String[]{});

        // This test ensures that Main.main returns normally without throwing exceptions,
        // performing IO, or leaving persistent state. No specific assertions needed beyond
        // successful execution.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: create a new game instance on a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Initial state: direction is RIGHT, head at (2,2)
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Change direction to LEFT, which should be ignored due to immediate reversal
        game.changeDirection(Main.Direction.LEFT);

        // Move the snake
        game.move();

        // Assert new head position, score, game-over state, and length after moving RIGHT
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: create a new game instance on a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Initial state: direction is RIGHT, head at (2,2)
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Place food at (3,2)
        game.setFoodPosition(3, 2);

        // Move the snake
        game.move();

        // Assert new head position, score, game-over state, and length after moving RIGHT onto food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}