
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        Main.main(new String[]{});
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
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // Ignored due to immediate reversal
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
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }
}