
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects.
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
        
        // After attempting to move LEFT immediately after starting, head stays moving RIGHT and game continues normally
        // Derivation: From A02, head initial position at (2,2); A07 ignores LEFT reversal request; A08 moves head RIGHT to (3,2); no food at (3,2); no collisions detected; score unchanged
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
        
        // After moving onto a food at (3,2), score should increase by 1 and snake should grow in length
        // Derivation: From A02, head initial position at (2,2); A09 places food at (3,2); A08 moves head RIGHT to (3,2); consumes food at (3,2); increments score to 1; length becomes 3
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(1, score);
        assertFalse(isGameOver);
        assertEquals(3, snakeLength);
    }
}