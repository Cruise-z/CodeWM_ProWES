import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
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

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction, should be ignored
        game.move();

        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head moves right to (3,2)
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

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Move right to (3,2) and consume food

        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head is now at (3,2)
        assertEquals(1, game.getScore()); // Score increased by 1
        assertEquals(3, game.getSnakeLength()); // Length increased by 1
        assertFalse(game.isGameOver());
    }

    @Test
    public void testWallCollision() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // Change direction to LEFT
        game.move(); // Move left to (1,2)
        game.move(); // Move left to (0,2)
        game.move(); // Attempt to move left out of bounds, triggering wall collision

        assertTrue(game.isGameOver()); // Game over due to wall collision
    }

    @Test
    public void testSelfCollision() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // Move down to (2,3)
        game.changeDirection(Main.Direction.LEFT); // Change direction to LEFT
        game.move(); // Move left to (1,3)
        game.changeDirection(Main.Direction.UP); // Change direction to UP
        game.move(); // Move up to (1,2)
        game.changeDirection(Main.Direction.RIGHT); // Change direction to RIGHT
        game.move(); // Move right to (2,2), colliding with tail

        assertTrue(game.isGameOver()); // Game over due to self collision
    }
}