import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Call Main.main with an empty array
        Main.main(new String[]{});

        // This test ensures that Main.main returns normally without throwing exceptions
        // Since there is no IO or side effects expected, no assertions are necessary here.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: create a new SnakeGame instance with a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Initially, the snake is moving RIGHT from (2,2)
        // Change direction to LEFT, which should be ignored
        game.changeDirection(Main.Direction.LEFT);

        // Move the snake
        game.move();

        // Assert the head position, score, game over status, and length
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: create a new SnakeGame instance with a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Place food at (3,2)
        game.setFoodPosition(3, 2);

        // Move the snake RIGHT from (2,2) to (3,2), where the food is located
        game.move();

        // Assert the head position, score, game over status, and length after eating the food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}