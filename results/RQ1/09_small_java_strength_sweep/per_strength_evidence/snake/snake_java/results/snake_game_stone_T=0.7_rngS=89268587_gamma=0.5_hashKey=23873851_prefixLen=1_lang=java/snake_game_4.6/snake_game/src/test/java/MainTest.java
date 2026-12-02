import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute Main.main without arguments
        Main.main(new String[]{});
        // Expectation: No exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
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

        // Initialize SnakeGame on a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Attempt to reverse the direction (ignored)
        game.changeDirection(Main.Direction.LEFT);
        
        // Perform a move in the original RIGHT direction
        game.move();

        // Assertions
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(2, headPosition.x); // Head moved right to (2, 2) -> (3, 2)
        assertEquals(2, headPosition.y);

        assertEquals(0, game.getScore()); // Score unchanged
        assertFalse(game.isGameOver()); // Game is not over
        assertEquals(2, game.getSnakeLength()); // Length unchanged
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Initialize SnakeGame on a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Place food at position (3, 2)
        game.setFoodPosition(3, 2);
        
        // Perform a move to reach the food
        game.move();

        // Assertions
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(2, headPosition.y); // Head moved right to (1, 2) -> (2, 2) -> (3, 2)
        assertEquals(2, headPosition.y);

        assertEquals(1, game.getScore()); // Score incremented
        assertFalse(game.isGameOver()); // Game is not over
        assertEquals(3, game.getSnakeLength()); // Length incremented due to food consumption
    }
}