import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute Main.main without arguments
        Main.main(new String[]{});
        // Expectation: No side effects, normal return, no persistent global state
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Initialize snake game
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Initial direction is RIGHT, move once
        game.changeDirection(Main.Direction.RIGHT);
        game.move();  // Head should move to (1, 2)
        // Try to reverse direction immediately
        game.changeDirection(Main.Direction.LEFT);
        // Move again
        game.move();  // Head should move to (2, 2), not reversed
        // Check head position
        Main.Point head = game.getHeadPosition();
        assertEquals(2, head.x);
        assertEquals(2, head.y);
        // Check score
        assertEquals(0, game.getScore());
        // Check game state
        assertFalse(game.isGameOver());
        // Check length
        assertEquals(2, game.getSnakeLength());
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

        // Initialize snake game
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Initial direction is RIGHT, set food position
        game.setFoodPosition(2, 2);  // Place food at (2, 2)
        // Initial state: head = (1, 2), food = (2, 2)
        game.changeDirection(Main.Direction.RIGHT);
        game.move();  // Head eats food, grows to length 3, moves to (2, 2)
        // Check head position
        Main.Point head = game.getHeadPosition();
        assertEquals(2, head.x);
        assertEquals(2, head.y);
        // Check score
        assertEquals(1, game.getScore());
        // Check game state
        assertFalse(game.isGameOver());
        // Check length
        assertEquals(3, game.getSnakeLength());
    }
}