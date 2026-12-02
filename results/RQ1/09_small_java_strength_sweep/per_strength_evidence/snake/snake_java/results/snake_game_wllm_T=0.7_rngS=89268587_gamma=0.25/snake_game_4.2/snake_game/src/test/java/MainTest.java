
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // By contract A01, main returns normally without throwing, does no external IO, and leaves no persistent global state.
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
        // Initial direction is RIGHT by contract
        snakeGame.changeDirection(Main.Direction.LEFT); // This should be ignored
        snakeGame.move(); // Move right (2,2) -> (3,2)
        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition);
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

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // Place food at (3,2) which is valid by precondition
        snakeGame.setFoodPosition(3, 2);
        // Move right (2,2) -> (3,2); consumes food at (3,2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move();
        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }
}