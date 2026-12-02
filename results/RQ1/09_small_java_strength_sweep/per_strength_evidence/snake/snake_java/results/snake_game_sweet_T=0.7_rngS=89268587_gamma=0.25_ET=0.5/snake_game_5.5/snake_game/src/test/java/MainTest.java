
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Call the main method without any arguments
        Main.main(new String[]{});
        // No assertions needed to check for normal return or side effects, per API contract
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Setup: Create a 5x5 snake game grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Verify initial condition
        assertEquals(Main.Direction.RIGHT, game.direction);
        // Ignore immediate reversal request (from RIGHT to LEFT)
        game.changeDirection(Main.Direction.LEFT);
        // Verify no change in direction
        assertEquals(Main.Direction.RIGHT, game.direction);
        // Make first move (from RIGHT) should go forward
        game.move();
        // Verify new head position, score, game-over state, and length
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A14 = public int getSnakeLength()
        // A06 = public boolean isGameOver()

        // Setup: Create a 5x5 snake game grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Place food at specific location
        game.setFoodPosition(3, 2);
        // Verify initial food position, head position, score, game-over state, and length
        assertEquals(new Main.Point(3, 2), game.food);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        // Make first move (from RIGHT) should go forward
        game.move();
        // Verify new head position, score, game-over state, and length after consumption of food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}