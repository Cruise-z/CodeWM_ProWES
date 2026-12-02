
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // By contract A01, main returns normally without side effects, does no external IO, and leaves no persistent global state.
        // No assertions needed to check for normal return or side effects.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // A07 = public void changeDirection(Main.Direction direction)
        snakeGame.changeDirection(Main.Direction.LEFT);
        // A08 = public void move()
        snakeGame.move();
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = snakeGame.getHeadPosition();
        // A05 = public int getScore()
        int score = snakeGame.getScore();
        // A06 = public boolean isGameOver()
        boolean isGameOver = snakeGame.isGameOver();
        // A14 = public int getSnakeLength()
        int snakeLength = snakeGame.getSnakeLength();
        
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        // Derivation: From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(0, score);
        assertFalse(isGameOver);
        assertEquals(2, snakeLength);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // A09 = public void setFoodPosition(int x, int y)
        snakeGame.setFoodPosition(3, 2);
        // A08 = public void move()
        snakeGame.move();
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = snakeGame.getHeadPosition();
        // A05 = public int getScore()
        int score = snakeGame.getScore();
        // A06 = public boolean isGameOver()
        boolean isGameOver = snakeGame.isGameOver();
        // A14 = public int getSnakeLength()
        int snakeLength = snakeGame.getSnakeLength();
        
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        // Derivation: From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(1, score);
        assertFalse(isGameOver);
        assertEquals(3, snakeLength);
    }
}