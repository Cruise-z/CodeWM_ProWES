import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Expected: Main.main returns normally without throwing, does no external IO, and leaves no persistent global state.
        Main.main(new String[]{});
        // No assertions needed as the method should simply return without any exceptions or side effects.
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
        // Expected: From initial RIGHT direction, requesting LEFT is ignored. After move(), head is at (3,2) on a 5×5 grid, score=0, gameOver=false, length=2.

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // Should be ignored
        game.move();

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
        // Expected: With food at (3,2) on a 5×5 grid, after one move RIGHT the head lands on food: score=1, length grows to 3, head=(3,2), gameOver=false.

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);
        game.move();

        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }

    @Test
    public void testWallCollision() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()
        // Expected: Moving right into the wall should result in gameOver=true.

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.reset(); // Ensure the snake starts at the center (2,2)
        game.changeDirection(Main.Direction.RIGHT);
        game.changeDirection(Main.Direction.RIGHT); // Move to (4,2)
        game.move(); // Move to (4,2)
        game.move(); // Move to (4,2)
        game.move(); // Move to (5,2), which is out of bounds

        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()
        // Expected: Moving in a way that results in the snake colliding with itself should result in gameOver=true.

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.reset(); // Ensure the snake starts at the center (2,2)
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // Move to (3,2)
        game.changeDirection(Main.Direction.DOWN);
        game.move(); // Move to (3,3)
        game.changeDirection(Main.Direction.LEFT);
        game.move(); // Move to (2,3)
        game.changeDirection(Main.Direction.UP);
        game.move(); // Move back to (2,2), colliding with the tail

        assertTrue(game.isGameOver());
    }
}