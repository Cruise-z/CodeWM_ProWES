import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute Main.main with empty arguments
        Main.main(new String[]{});
        // Expectation: main() should return normally without throwing, doing no external IO, and leaving no persistent global state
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

        // Fixture: new SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Calls: changeDirection(Main.Direction.LEFT); move()
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Assertions
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3, 2)");
        assertEquals(0, score, "Score should be 0");
        assertFalse(gameOver, "Game should not be over");
        assertEquals(2, snakeLength, "Snake length should be 2");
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

        // Fixture: new SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Calls: setFoodPosition(3, 2); move()
        game.setFoodPosition(3, 2);
        game.move();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Assertions
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3, 2)");
        assertEquals(1, score, "Score should be 1");
        assertEquals(3, snakeLength, "Snake length should be 3");
        assertFalse(gameOver, "Game should not be over");
    }
}