import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main runs without throwing exceptions and leaves no persistent state
        Main.main(new String[]{});
        // Since the method returns normally without external IO or side effects, no assertions are necessary here
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: Create a new SnakeGame instance with a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: Attempt to change direction to LEFT, which is ignored since current direction is RIGHT
        game.changeDirection(Main.Direction.LEFT);

        // Move the snake in the current direction (RIGHT)
        game.move();

        // Assertions: Check the state after the move
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head moved to (3,2)
        assertEquals(0, game.getScore()); // Score remains 0
        assertFalse(game.isGameOver()); // Game is not over
        assertEquals(2, game.getSnakeLength()); // Snake length remains 2
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: Create a new SnakeGame instance with a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Place food at (3,2)
        game.setFoodPosition(3, 2);

        // Move the snake in the current direction (RIGHT) to consume the food
        game.move();

        // Assertions: Check the state after the move
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head moved to (3,2)
        assertEquals(1, game.getScore()); // Score increased to 1
        assertFalse(game.isGameOver()); // Game is not over
        assertEquals(3, game.getSnakeLength()); // Snake length increased to 3
    }
}