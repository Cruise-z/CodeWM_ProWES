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

        // Calls: Attempt to change direction to LEFT, which is the opposite of the initial RIGHT direction
        game.changeDirection(Main.Direction.LEFT);

        // Move the snake once to see if the direction was ignored and it moved RIGHT instead
        game.move();

        // Expected: Head position should be (3,2), score should be 0, game should not be over, and length should be 2
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: Create a new SnakeGame instance with a 5x5 grid and set food at (3,2)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);

        // Move the snake once to see if it consumes the food at (3,2)
        game.move();

        // Expected: Head position should be (3,2), score should be 1, game should not be over, and length should be 3
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}