
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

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

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        snakeGame.changeDirection(Main.Direction.LEFT); // No-op, already right
        snakeGame.move(); // Move right to (3,2)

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
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2); // Place food at (3,2)
        snakeGame.changeDirection(Main.Direction.RIGHT); // No-op, already right
        snakeGame.move(); // Move right to (3,2), consume food

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);

        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }
}