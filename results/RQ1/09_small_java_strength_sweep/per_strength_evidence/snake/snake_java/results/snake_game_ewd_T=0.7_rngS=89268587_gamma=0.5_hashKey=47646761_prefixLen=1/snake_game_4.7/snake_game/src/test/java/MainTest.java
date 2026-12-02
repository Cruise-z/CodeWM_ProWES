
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
        assertNull(exception, "Main.main did not complete normally without exceptions");
        // Since Main.main does not have any observable output, this verifies it runs without exceptions.
        // Further verification can't be done based solely on the current main method functionality
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Direction direction)
        // A08 = public void move()
        // A04 = public Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        assertEquals(0, snakeGame.getScore()); // initial score is 0
        assertEquals(0, snakeGame.isGameOver() ? 1 : 0); // initial gameOver is false
        assertEquals(2, snakeGame.getSnakeLength()); // initial length is 2

        // Try reversing direction - Should be ignored
        snakeGame.changeDirection(Main.Direction.LEFT);
        assertEquals(0, snakeGame.isGameOver() ? 1 : 0);

        // Move once
        snakeGame.move();
        assertEquals(0, snakeGame.isGameOver() ? 1 : 0);
        assertEquals(0, snakeGame.getScore()); // no food consumed
        assertEquals(2, snakeGame.getSnakeLength());

        // Head position should be at (2+1, 2) as it moved RIGHT
        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);

        assertEquals(0, snakeGame.isGameOver() ? 1 : 0);
        assertEquals(0, snakeGame.getScore()); // no food consumed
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
        assertEquals(0, snakeGame.isGameOver() ? 1 : 0); // initial gameOver is false
        assertEquals(2, snakeGame.getSnakeLength());

        // Place food at (3,2)
        snakeGame.setFoodPosition(3, 2);
        assertEquals(0, snakeGame.isGameOver() ? 1 : 0);
        assertEquals(0, snakeGame.getScore()); // no food consumed
        assertEquals(2, snakeGame.getSnakeLength());

        // Move once - Head should reach the food position
        snakeGame.move();
        assertEquals(0, snakeGame.isGameOver() ? 1 : 0);
        assertEquals(1, snakeGame.getScore()); // food consumed, score incremented
        assertEquals(3, snakeGame.getSnakeLength());

        // Head position should be at (2+1, 2) as it moved RIGHT
        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);

        assertEquals(0, snakeGame.isGameOver() ? 1 : 0);
        assertEquals(1, snakeGame.getScore()); // food consumed, score is now 1
    }
}