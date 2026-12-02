import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A07 = public void changeDirection(Main.Direction direction)
        game.changeDirection(Main.Direction.LEFT); // Requesting immediate reversal, should be ignored
        // A08 = public void move()
        game.move();
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        // A05 = public int getScore()
        int score = game.getScore();
        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();
        // A14 = public int getSnakeLength()
        int snakeLength = game.getSnakeLength();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        // Derivation: From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(0, score);
        assertFalse(gameOver);
        assertEquals(2, snakeLength);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A09 = public void setFoodPosition(int x, int y)
        game.setFoodPosition(3, 2);
        // A08 = public void move()
        game.move();
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        // A05 = public int getScore()
        int score = game.getScore();
        // A14 = public int getSnakeLength()
        int snakeLength = game.getSnakeLength();
        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        // Derivation: From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(1, score);
        assertEquals(3, snakeLength);
        assertFalse(gameOver);
    }
}