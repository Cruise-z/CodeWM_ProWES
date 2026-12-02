import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This is a simple test to ensure the entry point runs without exceptions
        Main.main(new String[]{});
        // No external IO, System.exit, or side effects expected
        assertTrue(true, "Main.main should execute normally without throwing.");
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Changing direction to LEFT, which is an immediate reversal and should be ignored
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition, "Expected head position after move is (3, 2) on a 5x5 grid.");

        assertFalse(game.isGameOver(), "Game should not be over.");
        assertEquals(0, game.getScore(), "Score should be 0 as no food was consumed.");
        assertEquals(2, game.getSnakeLength(), "Snake length should be 2 as no growth occurred.");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Setting food at a specific location
        game.setFoodPosition(3, 2);

        // Moving the snake into the food
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition, "Expected head position after move is (3, 2) on a 5x5 grid.");

        assertFalse(game.isGameOver(), "Game should not be over.");
        assertEquals(1, game.getScore(), "Score should be 1 as food was consumed.");
        assertEquals(3, game.getSnakeLength(), "Snake length should be 3 as growth occurred due to food consumption.");
    }
}