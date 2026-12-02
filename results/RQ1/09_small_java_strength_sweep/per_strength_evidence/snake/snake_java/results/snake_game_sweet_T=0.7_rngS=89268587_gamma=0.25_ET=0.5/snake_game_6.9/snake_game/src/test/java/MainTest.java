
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

        // Setup: Create a 5x5 snake game, starting direction RIGHT and place some food at (2,2)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Check the state before changing direction
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertEquals(0, game.getScore());
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Ignore immediate reversal request (from RIGHT to LEFT)
        game.changeDirection(Main.Direction.LEFT);
        // Check the state (no change yet):
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertEquals(0, game.getScore());
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Make a move (from RIGHT towards (3,2))
        game.move();
        // Check the state (after move and ignoring previous reverse command from LEFT):
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertEquals(0, game.getScore());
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

        // Setup: Create a 5x5 snake game, starting direction RIGHT and place some food at (3,2)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);

        // Check the state before any moves (no change yet):
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertEquals(0, game.getScore());
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Make a move (from RIGHT towards (3,2)), food is located here, so we should grow and increment score
        game.move();
        // Check the state (after move and growing after consume food at (3,2)):
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
        assertEquals(1, game.getScore());
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
    }
}