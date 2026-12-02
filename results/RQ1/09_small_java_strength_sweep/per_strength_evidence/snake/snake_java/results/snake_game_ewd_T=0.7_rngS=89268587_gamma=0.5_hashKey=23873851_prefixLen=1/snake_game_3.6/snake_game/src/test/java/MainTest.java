import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute Main.main without arguments, ensure no exceptions are thrown
        String[] args = {};
        Main.main(args);
        // No assertions needed as main should return normally without external IO or System.exit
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

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction immediately
        game.move(); // Move snake right (since reversal was ignored)
        
        Main.Point expectedHeadPosition = new Main.Point(3, 2); // Initial: (2,2) -> move RIGHT: (3,2)
        int expectedScore = 0;
        boolean expectedGameOver = false;
        int expectedSnakeLength = 2;

        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        assertEquals(expectedHeadPosition.x, headPosition.x);
        assertEquals(expectedHeadPosition.y, headPosition.y);
        assertEquals(expectedScore, score);
        assertEquals(expectedGameOver, gameOver);
        assertEquals(expectedSnakeLength, snakeLength);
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

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // Snake should move to (3,2) and consume food

        Main.Point expectedHeadPosition = new Main.Point(3, 2); // Initial: (2,2) -> move RIGHT: (3,2)
        int expectedScore = 1;
        boolean expectedGameOver = false;
        int expectedSnakeLength = 3;

        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        assertEquals(expectedHeadPosition.x, headPosition.x);
        assertEquals(expectedHeadPosition.y, headPosition.y);
        assertEquals(expectedScore, score);
        assertEquals(expectedGameOver, gameOver);
        assertEquals(expectedSnakeLength, snakeLength);
    }
}