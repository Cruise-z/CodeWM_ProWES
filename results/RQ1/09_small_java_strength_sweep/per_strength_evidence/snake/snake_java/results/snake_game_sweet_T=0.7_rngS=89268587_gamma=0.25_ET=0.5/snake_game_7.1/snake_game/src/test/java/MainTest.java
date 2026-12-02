import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Main.main returns normally without throwing, does no external IO, and leaves no persistent global state.
        Main.main(new String[]{});
        // No assertions needed to ensure main() completes successfully without exceptions or side effects.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Setup: Create a 5x5 snake game, initially head positioned at the center.
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Verify initial condition
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Ignore immediate reversed direction
        game.changeDirection(Main.Direction.LEFT);
        // Verify no change on direction
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Make first movement should succeed without changes in other states other than snake's pos.
        game.move();
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A14 = public int getSnakeLength()
        // A06 = public boolean isGameOver()

        // Setup: Create a 5x5 snake game, initially head positioned at the center.
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Place food at a known loc: the right of the center snake's pos.
        game.setFoodPosition(3, 2);

        // Verify initial condition
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Make first movement should succeed without changes in other states other than snake's pos.
        game.move();
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
    }
}