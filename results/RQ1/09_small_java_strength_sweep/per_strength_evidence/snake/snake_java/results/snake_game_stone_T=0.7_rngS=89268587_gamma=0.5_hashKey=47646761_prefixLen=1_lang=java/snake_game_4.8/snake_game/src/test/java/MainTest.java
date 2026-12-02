import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Exception exception = null;
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            exception = e;
        }
        assertNull(exception, "Main.main did not return normally without exceptions");
        // Since there is no external side effect, there is no state to check
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        assertEquals(0, snakeGame.getScore()); // initial score is 0
        assertEquals(2, snakeGame.getSnakeLength()); // initial length is 2
        assertEquals(false, snakeGame.isGameOver()); // initial gameOver is false

        Point initialHead = snakeGame.getHeadPosition();
        assertEquals(2, initialHead.x); // initial x-coordinate is center
        assertEquals(2, initialHead.y); // initial y-coordinate is center

        snakeGame.changeDirection(Main.Direction.LEFT);
        assertEquals(initialHead, snakeGame.getHeadPosition(), "Requesting LEFT after initial RIGHT should be ignored");

        snakeGame.changeDirection(Main.Direction.UP); // change to UP
        assertEquals(false, snakeGame.isGameOver());
        assertEquals(0, snakeGame.getScore());

        snakeGame.move();
        Point headAfterMove = snakeGame.getHeadPosition();
        assertEquals(2, headAfterMove.x); // same column
        assertEquals(1, headAfterMove.y); // move one row up

        assertEquals(0, snakeGame.getScore()); // no food consumed
        assertEquals(2, snakeGame.getSnakeLength()); // no growth
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Point getHeadPosition()
        // A05 = public int getScore()
        // A14 = public int getSnakeLength()
        // A06 = public boolean isGameOver()

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        assertEquals(0, snakeGame.getScore()); // initial score is 0
        assertEquals(2, snakeGame.getSnakeLength()); // initial length is 2
        assertEquals(false, snakeGame.isGameOver()); // initial gameOver is false

        Point initialHead = snakeGame.getHeadPosition();
        assertEquals(2, initialHead.x); // initial x-coordinate is center
        assertEquals(2, initialHead.y); // initial y-coordinate is center

        snakeGame.setFoodPosition(3, 2); // place food right next to initial position
        assertEquals(false, snakeGame.isGameOver()); // no collision yet

        snakeGame.changeDirection(Main.Direction.RIGHT); // change to RIGHT
        assertEquals(false, snakeGame.isGameOver());
        assertEquals(0, snakeGame.getScore());

        snakeGame.move();
        Point headAfterMove = snakeGame.getHeadPosition();
        assertEquals(3, headAfterMove.x); // move one row to the right
        assertEquals(2, headAfterMove.y); // same column

        assertEquals(1, snakeGame.getScore()); // food consumed
        assertEquals(3, snakeGame.getSnakeLength()); // grew in length
    }
}