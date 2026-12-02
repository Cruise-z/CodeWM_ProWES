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
        assertEquals(snakeGame.getDirection().toString(), "RIGHT"); // change to LEFT is ignored, direction is still RIGHT
        assertEquals(initialHead.x, snakeGame.getHeadPosition().x); // no move occurred, head remains the same
        assertEquals(initialHead.y, snakeGame.getHeadPosition().y);

        snakeGame.changeDirection(Main.Direction.RIGHT); // redundant but no-op
        assertEquals(snakeGame.getDirection().toString(), "RIGHT");
        assertEquals(initialHead.x, snakeGame.getHeadPosition().x);
        assertEquals(initialHead.y, snakeGame.getHeadPosition().y);

        snakeGame.changeDirection(Main.Direction.UP); // change to UP
        assertEquals(snakeGame.getDirection().toString(), "UP");

        snakeGame.move();
        Point newHead = snakeGame.getHeadPosition();
        assertEquals(2, newHead.x); // same column
        assertEquals(1, newHead.y); // moves up one row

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

        assertEquals(null, snakeGame.food); // no food initially placed
        int foodX = 3;
        int foodY = 2;
        snakeGame.setFoodPosition(foodX, foodY);
        assertNotNull(snakeGame.food); // food is placed
        assertEquals(foodX, snakeGame.food.x); // food is placed at correct x-coordinate
        assertEquals(foodY, snakeGame.food.y); // food is placed at correct y-coordinate

        assertEquals(snakeGame.getDirection().toString(), "RIGHT"); // initial direction is RIGHT

        snakeGame.move();
        Point newHead = snakeGame.getHeadPosition();
        assertEquals(foodX, newHead.x); // moves to where food is placed
        assertEquals(foodY, newHead.y);
        assertEquals(1, snakeGame.getScore()); // food consumed, score increments
        assertEquals(3, snakeGame.getSnakeLength()); // body grows
    }
}