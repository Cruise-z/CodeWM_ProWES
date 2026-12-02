
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects.
        // No assertions needed to check for normal return or side effect as per the test method requirement.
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
        // From A02, initial head=(2,2), direction=RIGHT, length=2
        // A07: Requesting LEFT
        snakeGame.changeDirection(Main.Direction.LEFT);
        // A07: Ignoring immediate reversal LEFT
        // A08: Moving RIGHT
        snakeGame.move();
        // A08: After move(), head is at (3,2) on a 5x5 grid, score=0, gameOver=false, length=2
        Main.Point expectedHead = new Main.Point(3, 2);
        assertEquals(expectedHead, snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore(), "score should remain 0");
        assertFalse(snakeGame.isGameOver(), "gameOver should remain false");
        assertEquals(2, snakeGame.getSnakeLength(), "length should remain 2");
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
        // A02: initial head=(2,2), direction=RIGHT
        // A09: Setting food at (3,2) meeting A09 preconditions
        snakeGame.setFoodPosition(3, 2);
        // A08: Moving RIGHT
        snakeGame.move();
        // A08: After move() to (3,2):
        // Consumed food:
        // - score++, growth: keep tail, clear food:
        // - Head landed on food (3,2); Score incremented; length grew (tail kept)
        Main.Point expectedHead = new Main.Point(3, 2);
        assertEquals(expectedHead, snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore(), "score should be 1 after consuming food at the right position");
        assertFalse(snakeGame.isGameOver(), "gameOver should remain false after successful food consumption without collision");
        assertEquals(3, snakeGame.getSnakeLength(), "body length should grow to 3");
    }
}