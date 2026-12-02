
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Expected: Main.main returns normally without throwing, does no external IO, and leaves no persistent global state.
        Main.main(new String[]{});
        // No assertions needed as the main method should just execute without exceptions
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
        // Expected: From initial RIGHT direction, requesting LEFT is ignored. After move(), head is at (3,2) on a 5x5 grid, score=0, gameOver=false, length=2.

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        snakeGame.changeDirection(Main.Direction.LEFT); // This should be ignored
        snakeGame.move();
        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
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
        // Expected: With food at (3,2) on a 5x5 grid, after one move RIGHT the head lands on food: score=1, length grows to 3, head=(3,2), gameOver=false.

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }
}