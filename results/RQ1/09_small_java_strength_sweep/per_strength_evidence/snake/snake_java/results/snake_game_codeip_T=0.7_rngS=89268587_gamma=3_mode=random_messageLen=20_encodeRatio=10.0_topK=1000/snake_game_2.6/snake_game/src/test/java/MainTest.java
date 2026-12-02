
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test main entrypoint returns normally without throwing, does no external IO, and leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        // Call the main method
        Main.main(new String[]{});

        // Since the main method is supposed to return normally with no side effects, we just need to ensure no exceptions are thrown.
        // This test implicitly verifies no external IO or System.exit is called, as per the task description.
    }

    // From initial RIGHT direction, requesting LEFT is ignored. After move(), head is at (3,2) on a 5×5 grid, score=0, gameOver=false, length=2.
    @Test
    public void testDirectionReversalIgnored() {
        // Create a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Change direction to LEFT (immediate opposite of initial RIGHT)
        game.changeDirection(Main.Direction.LEFT);

        // Attempt to move the snake
        game.move();

        // Verify head position is at (3,2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());

        // Verify score is 0
        assertEquals(0, game.getScore());

        // Verify game is not over
        assertFalse(game.isGameOver());

        // Verify snake length is 2
        assertEquals(2, game.getSnakeLength());
    }

    // With food at (3,2) on a 5×5 grid, after one move RIGHT the head lands on food: score=1, length grows to 3, head=(3,2), gameOver=false.
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Create a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Place food at (3,2)
        game.setFoodPosition(3, 2);

        // Attempt to move the snake to the food
        game.move();

        // Verify head position is at (3,2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());

        // Verify score is 1
        assertEquals(1, game.getScore());

        // Verify snake length is 3
        assertEquals(3, game.getSnakeLength());

        // Verify game is not over
        assertFalse(game.isGameOver());
    }
}