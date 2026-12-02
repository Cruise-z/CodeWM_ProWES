
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Call the main method without any arguments
        Main.main(new String[]{});
        // No assertions needed as the main method should run without side effects and return normally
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

        // Setup: Create a new SnakeGame instance on a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Verify initial state: default direction is RIGHT, head at (2,2), score is 0, game is not over, length is 2
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Action: Request to change direction to LEFT
        game.changeDirection(Main.Direction.LEFT);
        // Verify: Direction is still RIGHT because left is the opposite of the current direction
        // Additional Move: Move in the current direction (RIGHT)
        game.move();
        // Verify new state: Head is at (3,2), score is 0, game is not over, length is 2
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

        // Setup: Create a new SnakeGame instance on a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Verify initial state: default direction is RIGHT, head at (2,2), score is 0, game is not over, length is 2
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Action: Place food at the point (3,2)
        game.setFoodPosition(3, 2);
        // Verify: Food is placed correctly
        // Additional Move: Move in the current direction (RIGHT)
        game.move();
        // Verify new state: Head is at (3,2), score is 1, game is not over, length is 3
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}