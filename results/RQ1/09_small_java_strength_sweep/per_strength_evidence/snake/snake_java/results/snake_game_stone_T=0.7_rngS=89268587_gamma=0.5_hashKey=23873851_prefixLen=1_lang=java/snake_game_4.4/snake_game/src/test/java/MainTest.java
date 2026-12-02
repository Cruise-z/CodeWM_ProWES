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
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Initialize SnakeGame
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Initial state: head = (2, 2), direction = RIGHT, length = 2

        // Try to reverse direction immediately (LEFT is reverse of RIGHT)
        game.changeDirection(Main.Direction.LEFT);
        // Perform a move
        game.move();

        // Check head position, score, game state, and snake length
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head moved to (3, 2)
        assertEquals(0, game.getScore()); // Score unchanged
        assertFalse(game.isGameOver()); // Game continues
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

        // Initialize SnakeGame
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Initial state: head = (2, 2), direction = RIGHT, length = 2

        // Place food on (3, 2)
        game.setFoodPosition(3, 2);
        // Perform a move
        game.move();

        // Check head position, score, game state, and snake length
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head moved to (3, 2)
        assertEquals(1, game.getScore()); // Score incremented
        assertFalse(game.isGameOver()); // Game continues
        assertEquals(3, game.getSnakeLength()); // Length incremented
    }

    @Test
    public void testWallCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Initialize SnakeGame
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Initial state: head = (2, 2), direction = RIGHT, length = 2

        // Change direction to LEFT
        game.changeDirection(Main.Direction.LEFT);
        // Perform moves to reach left boundary
        game.move();  // Head at (1, 2)
        game.changeDirection(Main.Direction.UP);
        game.move();  // Head at (1, 1)
        game.changeDirection(Main.Direction.LEFT);
        game.move();  // Head at (0, 1)
        game.changeDirection(Main.Direction.DOWN);
        game.move();  // Head at (0, 2)
        game.changeDirection(Main.Direction.DOWN);
        game.move();  // Head at (0, 3)
        game.changeDirection(Main.Direction.DOWN);
        game.move();  // Head at (0, 4)

        // Perform a move that causes wall collision
        game.changeDirection(Main.Direction.DOWN);
        game.move();

        // Check game state
        assertTrue(game.isGameOver()); // Game ends due to wall collision
    }
}