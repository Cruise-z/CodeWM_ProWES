import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute Main.main with empty arguments
        Main.main(new String[]{});
        // Expectation: main() should return normally without throwing, doing no external IO, and leaving no persistent global state
        // This is implicit in not throwing and not having side effects, which we verify by running the method
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A04 = public Main.Point getHeadPosition()
        Main.Point initialHeadPosition = game.getHeadPosition();

        // A07 = public void changeDirection(Main.Direction direction)
        game.changeDirection(Main.Direction.LEFT); // This should be ignored because the current direction is RIGHT

        // A08 = public void move()
        game.move();

        // A04 = public Main.Point getHeadPosition()
        Main.Point newHeadPosition = game.getHeadPosition();

        // A05 = public int getScore()
        int score = game.getScore();

        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();

        // A14 = public int getSnakeLength()
        int length = game.getSnakeLength();

        // Expectation: getHeadPosition() should return new Main.Point(3, 2)
        //              getScore() should return 0
        //              isGameOver() should return false
        //              getSnakeLength() should return 2
        assertEquals(new Main.Point(3, 2), newHeadPosition);
        assertEquals(0, score);
        assertFalse(gameOver);
        assertEquals(2, length);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A09 = public void setFoodPosition(int x, int y)
        game.setFoodPosition(3, 2);

        // A04 = public Main.Point getHeadPosition()
        Main.Point initialHeadPosition = game.getHeadPosition();

        // A08 = public void move()
        game.move();

        // A04 = public Main.Point getHeadPosition()
        Main.Point newHeadPosition = game.getHeadPosition();

        // A05 = public int getScore()
        int score = game.getScore();

        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();

        // A14 = public int getSnakeLength()
        int length = game.getSnakeLength();

        // Expectation: getHeadPosition() should return new Main.Point(3, 2)
        //              getScore() should return 1
        //              isGameOver() should return false
        //              getSnakeLength() should return 3
        assertEquals(new Main.Point(3, 2), newHeadPosition);
        assertEquals(1, score);
        assertFalse(gameOver);
        assertEquals(3, length);
    }

    @Test
    public void testWallCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A04 = public Main.Point getHeadPosition()
        Main.Point initialHeadPosition = game.getHeadPosition();

        // Change direction to LEFT and move to reach the wall
        game.changeDirection(Main.Direction.LEFT);
        game.move(); // Head at (1,2)
        game.move(); // Head at (0,2)
        game.move(); // Head out of bounds (-1,2), game over

        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();

        // Expectation: isGameOver() should return true
        assertTrue(gameOver);
    }

    @Test
    public void testSelfCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A04 = public Main.Point getHeadPosition()
        Main.Point initialHeadPosition = game.getHeadPosition();

        // Make the body long enough to collide with itself
        game.changeDirection(Main.Direction.DOWN);
        game.move(); // Head at (2,3)
        game.changeDirection(Main.Direction.LEFT);
        game.move(); // Head at (1,3)
        game.move(); // Head at (0,3)
        game.changeDirection(Main.Direction.UP);
        game.move(); // Head at (0,2)
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // Head at (1,2)
        game.changeDirection(Main.Direction.DOWN);
        game.move(); // Head at (1,3)
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // Head at (2,3)

        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();

        // Expectation: isGameOver() should return true
        assertTrue(gameOver);
    }

    @Test
    public void testReset() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A04 = public Main.Point getHeadPosition()
        Main.Point initialHeadPosition = game.getHeadPosition();

        // Change state
        game.changeDirection(Main.Direction.DOWN);
        game.move(); // Head at (2,3)
        game.setFoodPosition(2, 3);
        game.move(); // Head at (2,3), score at 1, game over

        // A06 = public boolean isGameOver()
        boolean gameOverPreReset = game.isGameOver();

        // A05 = public int getScore()
        int scorePreReset = game.getScore();

        // A04 = public Main.Point getHeadPosition()
        Main.Point headPreReset = game.getHeadPosition();

        // A014 = public int getSnakeLength()
        int lengthPreReset = game.getSnakeLength();

        // A03 = public void reset()
        game.reset();

        // A04 = public Main.Point getHeadPosition()
        Main.Point headPostReset = game.getHeadPosition();

        // A05 = public int getScore()
        int scorePostReset = game.getScore();

        // A06 = public boolean isGameOver()
        boolean gameOverPostReset = game.isGameOver();

        // A014 = public int getSnakeLength()
        int lengthPostReset = game.getSnakeLength();

        // Expectation: Pre-reset: gameOverPreReset is true, scorePreReset is 1, headPreReset is (2,3), lengthPreReset is 3
        //              Post-reset: gameOverPostReset is false, scorePostReset is 0, headPostReset is (2,2), lengthPostReset is 2
        assertTrue(gameOverPreReset);
        assertEquals(1, scorePreReset);
        assertEquals(new Main.Point(2,3), headPreReset);
        assertEquals(3, lengthPreReset);

        assertFalse(gameOverPostReset);
        assertEquals(0, scorePostReset);
        assertEquals(new Main.Point(2,2), headPostReset);
        assertEquals(2, lengthPostReset);
    }
}