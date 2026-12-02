import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply verifies that the main method runs without throwing exceptions
        Main.main(new String[]{});
        // Since there are no side effects or external IO, we just ensure it completes successfully
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // This should be ignored as it reverses the current direction RIGHT
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head moves right to (3,2)
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Setting food at (3,2)
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head moves right to (3,2) and consumes food
        assertEquals(1, game.getScore()); // Score should be incremented
        assertEquals(3, game.getSnakeLength()); // Length should grow
        assertFalse(game.isGameOver());
    }
}