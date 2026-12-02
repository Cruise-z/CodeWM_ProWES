
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects.
        // No assertions needed as the main method has no visible effect and does not return anything.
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
        snakeGame.changeDirection(Main.Direction.LEFT); // This should be ignored as the current direction is RIGHT
        snakeGame.move(); // Move RIGHT from initial position

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition()); // After moving, head should be at (3,2) on a 5x5 grid
        assertEquals(0, snakeGame.getScore()); // No food was consumed, so score should remain 0
        assertFalse(snakeGame.isGameOver()); // No collision, game should continue
        assertEquals(2, snakeGame.getSnakeLength()); // No growth, snake length remains 2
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
        snakeGame.move(); // Move RIGHT from initial position, which leads to consuming the food at (3,2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition()); // After moving, head should be at the food position (3,2)
        assertEquals(1, snakeGame.getScore()); // Food consumed, so score should increment to 1
        assertFalse(snakeGame.isGameOver()); // No collision, game should continue
        assertEquals(3, snakeGame.getSnakeLength()); // Growth from eating food, snake length becomes 3
    }
}