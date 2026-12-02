import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute the main method
        Main.main(new String[]{});
        // No assertions needed as main does not return anything and has no side effects other than creating and manipulating the SnakeGame
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A07 = public void changeDirection(Main.Direction direction)
        game.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction
        // A08 = public void move()
        game.move(); // Move snake
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        // A05 = public int getScore()
        int score = game.getScore();
        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();
        // A14 = public int getSnakeLength()
        int snakeLength = game.getSnakeLength();

        // Expected head position should be (3,2) after moving RIGHT from default (2,2)
        assertEquals(new Main.Point(3, 2), headPosition);
        // Score should remain 0 as food was not eaten
        assertEquals(0, score);
        // Game should not be over
        assertFalse(gameOver);
        // Snake length should remain 2
        assertEquals(2, snakeLength);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A09 = public void setFoodPosition(int x, int y)
        game.setFoodPosition(4, 2); // Place food at (4,2)
        // A08 = public void move()
        game.move(); // Move snake to (3,2)
        game.move(); // Move snake to (4,2) and eat food, grow snake to length 3
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        // A05 = public int getScore()
        int score = game.getScore();
        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();
        // A14 = public int getSnakeLength()
        int snakeLength = game.getSnakeLength();

        // Expected head position should be (4,2) after moving RIGHT twice
        assertEquals(new Main.Point(4, 2), headPosition);
        // Score should be 1 as food was eaten
        assertEquals(1, score);
        // Game should not be over
        assertFalse(gameOver);
        // Snake length should be 3 after eating food
        assertEquals(3, snakeLength);
    }
}