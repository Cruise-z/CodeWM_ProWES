import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No need to capture output, just ensure it runs without throwing exceptions
        Main.main(new String[]{});
        // No external IO or System.exit, and no persistent global state is modified
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // This should be ignored
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Moves right from (2,2) to (3,2)
        assertEquals(2, headPosition.y);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Move right from (2,2) to (3,2)
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Head lands on food
        assertEquals(2, headPosition.y);
        assertEquals(1, game.getScore()); // Score increases
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength()); // Length grows by 1
    }
}