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

        Point initialPosition = snakeGame.getHeadPosition();
        assertEquals(2, initialPosition.x); // initial x position is center
        assertEquals(2, initialPosition.y); // initial y position is center

        snakeGame.changeDirection(Main.Direction.LEFT);
        assertEquals(initialPosition, snakeGame.getHeadPosition(), "Requesting LEFT after initial RIGHT should be ignored");

        snakeGame.changeDirection(Main.Direction.UP); // change to UP
        assertEquals(false, snakeGame.isGameOver());
        assertEquals(0, snakeGame.getScore());

        snakeGame.move();
        Point expectedHeadPositionUp = new Point(2, 1);
        assertEquals(expectedHeadPositionUp, snakeGame.getHeadPosition(), "After move UP, head position should be (2, 1)");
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

        Point initialPosition = snakeGame.getHeadPosition();
        assertEquals(2, initialPosition.x); // initial x position is center
        assertEquals(2, initialPosition.y); // initial y position is center

        snakeGame.setFoodPosition(3, 2); // Place food right ahead
        assertEquals(false, snakeGame.isGameOver());
        assertEquals(0, snakeGame.getScore());

        snakeGame.changeDirection(Main.Direction.RIGHT); // change to RIGHT
        assertEquals(false, snakeGame.isGameOver());
        assertEquals(0, snakeGame.getScore());

        snakeGame.move();
        Point expectedHeadPositionRight = new Point(3, 2);
        assertEquals(expectedHeadPositionRight, snakeGame.getHeadPosition(), "After move RIGHT, head position should be (3, 2)");

        assertEquals(1, snakeGame.getScore()); // food consumed, score should be 1
        assertEquals(3, snakeGame.getSnakeLength()); // food consumed, snake length should grow
    }
}