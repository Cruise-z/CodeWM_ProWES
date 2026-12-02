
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
        // A07 = public void changeDirection(Direction direction)
        // A08 = public void move()
        // A04 = public Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // From initial RIGHT direction, requesting LEFT is ignored.
        snakeGame.changeDirection(Main.Direction.LEFT);
        // After move(), head is at (2,2)+RIGHT => (3,2) on a 5x5 grid.
        snakeGame.move();
        
        // Verify results
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition()); // A04
        assertEquals(0, snakeGame.getScore());                            // A05
        assertFalse(snakeGame.isGameOver());                             // A06
        assertEquals(2, snakeGame.getSnakeLength());                       // A14
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // Place food at a known position (e.g., (3,2)).
        snakeGame.setFoodPosition(3, 2);
        // After moving, snake should grow and consume food.
        snakeGame.move();
        
        // Verify results
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition()); // A04
        assertEquals(1, snakeGame.getScore());                            // A05
        assertFalse(snakeGame.isGameOver());                             // A06
        assertEquals(3, snakeGame.getSnakeLength());                       // A14
    }
}