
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
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Setup: Create a 5x5 snake game, starting direction RIGHT by default
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Verify initial states for head positions
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        
        // Ignore immediate reversed direction request (from RIGHT to LEFT)
        game.changeDirection(Main.Direction.LEFT);
        // After changing to RIGHT and performing first move
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        
        // Verify new head position, unchanged score, game not over, snake length still 2
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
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

        // Setup: Create a 5x5 snake game, starting direction RIGHT by default
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Verify initial states for head positions
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Place food at a known safe spot (x=3, y=2); right ahead from initial pos.
        game.setFoodPosition(3, 2);

        // Advance head: new head goes from (2,2) to (3,2); consumes food at (3,2); snake growth
        game.move();

        // Verify new head position, incremented score, snake growth; food cleared, game not over
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}